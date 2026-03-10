import java.io.Serializable;

public class StudentProfile implements Serializable {
    private String username;

    public StudentProfile(String username){
        this.username = username;
    }

    public String getUsername(){
        return username;
    }
}
