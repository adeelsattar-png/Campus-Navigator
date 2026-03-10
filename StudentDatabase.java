import java.io.*;
import java.util.*;

public class StudentDatabase {
    private static final String FILE = "users.dat";

    public static void save(Map<String, User> users){
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))){
            out.writeObject(users);
        } catch(Exception e){ e.printStackTrace(); }
    }

    public static Map<String, User> load(){
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))){
            return (Map<String, User>) in.readObject();
        } catch(Exception e){ return new HashMap<>(); }
    }
}
