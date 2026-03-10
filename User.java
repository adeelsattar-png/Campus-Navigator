
import java.io.Serializable;

public abstract class User implements Serializable {
    protected String username;
    protected String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String u, String p){
        return username.equals(u) && password.equals(p);
    }

    public abstract String getRole();

}



// │
// ├─ Backend/                
// │   ├─ User.java           
// │   ├─ Student.java       
// │   ├─ Admin.java        
// │   ├─ StudentProfile.java 
// │   ├─ Alarm.java          
// │   ├─ CampusMap.java      
// │   └─ StudentDatabase.java
// │
// ├─ Frontend/               
// │   ├─ CampusNavigatorGUI.java 
// │   └─ MainLauncher.java     
// └─ students.dat            

