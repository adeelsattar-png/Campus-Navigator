import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Student extends User implements Serializable {
    private StudentProfile profile;
    private List<Alarm> alarms;

    public Student(String username, String password) {
        super(username,password);
        profile = new StudentProfile(username);
        alarms = new ArrayList<>();
    }

    public StudentProfile getProfile(){ return profile; }

    public void addAlarm(Alarm a){ alarms.add(a); }

    public List<Alarm> getAlarms(){ return alarms; }

    @Override
    public String getRole(){ return "Student"; }
}

