import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.util.Map;

public class CampusNavigatorGUI {
    private JFrame frame;
    private JTextField userField;
    private JPasswordField passField;
    private JComboBox<String> roleBox;

    private Map<String, User> users;
    private CampusMap campus;

    public CampusNavigatorGUI(){
        users = StudentDatabase.load();
        campus = new CampusMap();

        if(!users.containsKey("admin")){
            users.put("admin", new Admin("admin", "admin123"));
            StudentDatabase.save(users);
        }

        initLoginGUI();
    }

    private void initLoginGUI(){
        frame = new JFrame("Campus Navigator - Login/Register");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(6,1,5,5));
        frame.getContentPane().setBackground(Color.LIGHT_GRAY);

        userField = new JTextField();
        passField = new JPasswordField();
        roleBox = new JComboBox<>(new String[]{"Student", "Admin"});

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        frame.add(new JLabel("Username:"));
        frame.add(userField);
        frame.add(new JLabel("Password:"));
        frame.add(passField);
        frame.add(new JLabel("Role:"));
        frame.add(roleBox);

        JPanel panel = new JPanel();
        panel.add(loginBtn);
        panel.add(registerBtn);
        frame.add(panel);

        loginBtn.addActionListener(e -> login());
        registerBtn.addActionListener(e -> register());

        frame.setVisible(true);
    }

    private void login(){
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();
        String role = roleBox.getSelectedItem().toString();

        if(users.containsKey(username) &&
           users.get(username).login(username,password) &&
           users.get(username).getRole().equals(role)){

            JOptionPane.showMessageDialog(frame,"Login Successful!");
            frame.dispose();

            User user = users.get(username);
            if(role.equals("Admin")){
                showAdminDashboard((Admin)user);
            } else {
                showStudentDashboard((Student)user);
            }
        } else {
            JOptionPane.showMessageDialog(frame,"Login Failed!");
        }
    }

    private void register(){
        String username = userField.getText().trim();
        String password = new String(passField.getPassword()).trim();
        String role = roleBox.getSelectedItem().toString();

        if(users.containsKey(username)){
            JOptionPane.showMessageDialog(frame,"Username already exists!");
            return;
        }

        User user;
        if(role.equals("Admin")){
            user = new Admin(username,password);
        } else {
            user = new Student(username,password);
        }

        users.put(username,user);
        StudentDatabase.save(users);
        JOptionPane.showMessageDialog(frame,"Registration Successful!");
    }

    // ================== STUDENT DASHBOARD ==================
    private void showStudentDashboard(Student student){
        JFrame dash = new JFrame("Student Dashboard - " + student.getProfile().getUsername());
        dash.setSize(700,500);
        dash.setLayout(new BorderLayout());
        dash.getContentPane().setBackground(Color.WHITE);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        dash.add(new JScrollPane(textArea), BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(2,2,5,5));
        JButton profileBtn = new JButton("Profile");
        JButton alarmsBtn = new JButton("Add Alarm");
        JButton locationsBtn = new JButton("Search Location");
        JButton logoutBtn = new JButton("Logout");

        panel.add(profileBtn);
        panel.add(alarmsBtn);
        panel.add(locationsBtn);
        panel.add(logoutBtn);
        dash.add(panel, BorderLayout.SOUTH);

        profileBtn.addActionListener(e -> textArea.setText("Profile: "+student.getProfile().getUsername()));

        alarmsBtn.addActionListener(e -> {
            String msg = JOptionPane.showInputDialog(dash,"Alarm Message:");
            String time = JOptionPane.showInputDialog(dash,"Time (HH:MM):");
            if(msg!=null && time!=null){
                try{
                    LocalTime t = LocalTime.parse(time);
                    student.addAlarm(new Alarm(msg,t));
                    StudentDatabase.save(users);
                    JOptionPane.showMessageDialog(dash,"Alarm Added!");
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(dash,"Invalid Time Format!");
                }
            }
        });

        // ----------------- UPDATED LOCATION SEARCH -----------------
        locationsBtn.addActionListener(e -> {
            // Show only location names
            String[] locArray = campus.getLocationNames().toArray(new String[0]);

            String selectedLocation = (String) JOptionPane.showInputDialog(
                    dash,
                    "Select a location:",
                    "Campus Locations",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    locArray,
                    locArray[0]
            );

            if(selectedLocation != null){
                // Show full description/directions
                String info = campus.getLocationInfo(selectedLocation);
                textArea.setText(selectedLocation + " -> " + info);
            }
        });

        logoutBtn.addActionListener(e -> {
            dash.dispose();
            initLoginGUI();
        });

        dash.setVisible(true);
    }

    // ================== ADMIN DASHBOARD ==================
    private void showAdminDashboard(Admin admin){
        JFrame dash = new JFrame("Admin Dashboard - " + admin.username);
        dash.setSize(700,500);
        dash.setLayout(new BorderLayout());
        dash.getContentPane().setBackground(Color.WHITE);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        dash.add(new JScrollPane(textArea), BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(2,2,5,5));
        JButton addLocBtn = new JButton("Add Location");
        JButton viewLocBtn = new JButton("All Locations");
        JButton viewUsersBtn = new JButton("View Users");
        JButton logoutBtn = new JButton("Logout");

        panel.add(addLocBtn);
        panel.add(viewLocBtn);
        panel.add(viewUsersBtn);
        panel.add(logoutBtn);
        dash.add(panel, BorderLayout.SOUTH);

        addLocBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(dash,"Enter Location Name:");
            if(name != null && !name.trim().isEmpty()){
                String info = JOptionPane.showInputDialog(dash,"Enter Location Info/Description:");
                if(info != null && !info.trim().isEmpty()){
                    campus.addLocation(name, info);
                    JOptionPane.showMessageDialog(dash,"Location Added!");
                }
            }
        });

        viewLocBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for(String loc : campus.getLocationNames()){
                sb.append(loc).append(" -> ").append(campus.getLocationInfo(loc)).append("\n");
            }
            textArea.setText(sb.toString());
        });

        viewUsersBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for(User u : users.values()) sb.append(u.getRole()).append(": ").append(u.username).append("\n");
            textArea.setText(sb.toString());
        });

        logoutBtn.addActionListener(e -> {
            dash.dispose();
            initLoginGUI();
        });

        dash.setVisible(true);
    }
}
