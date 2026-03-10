
import java.io.Serializable;
import java.time.LocalTime;

public class Alarm implements Serializable {
    private String message;
    private LocalTime time;

    public Alarm(String message, LocalTime time){
        this.message = message;
        this.time = time;
    }

    public LocalTime getTime(){ return time; }

    @Override
    public String toString(){
        return message + " at " + time;
    }
}