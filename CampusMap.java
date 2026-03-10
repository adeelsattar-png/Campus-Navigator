import java.io.Serializable;
import java.util.*;

public class CampusMap implements Serializable {
    private Map<String, String> locations; // name -> description

    public CampusMap(){
        locations = new LinkedHashMap<>();
        locations.put("Library", "Near the main gate");
        locations.put("Cafeteria", "Next to the gym, serves food");
        locations.put("Lab 1", "First floor of Science block");
        locations.put("Lab 2", "Second floor of Science block");
        locations.put("Admin Block", "Center of campus, for administration");
        locations.put("Auditorium", "Opposite the library");
        locations.put("Gym", "Next to the cafeteria");
        locations.put("Parking Lot", "Near the main entrance");
    }

    public Set<String> getLocationNames(){ return locations.keySet(); }

    public String getLocationInfo(String name){
        return locations.getOrDefault(name, "Location details not found.");
    }

    public void addLocation(String name, String info){
        locations.put(name, info);
    }
}
