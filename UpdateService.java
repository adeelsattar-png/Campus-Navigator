import java.io.Serializable;
import java.util.*;

public class UpdateService implements Serializable {
    private List<String> updates;

    public UpdateService(){
        updates = new ArrayList<>(Arrays.asList(
            "New Lab Schedule", "Cafeteria Menu Updated", "Library Timing Changed"
        ));
    }

    public List<String> getUpdates(){ return updates; }
}
