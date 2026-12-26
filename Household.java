import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Household {
    private String id;
    private String name;
    private String adresse;
    private LocalDate joiningDate;
    private List<RecyclingEvent> events;
    private double totalPoints;

    public Household(String id, String name, String adresse, LocalDate joiningDate) {
        this.id = id;
        this.name = name;
        this.adresse = adresse;
        this.joiningDate = LocalDate.now();
        this.totalPoints = 0.0;
        this.events = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public double getTotalWeight() {
        double totalWeight = 0.0;
        for (RecyclingEvent event : events) {
            totalWeight += event.getWeight();
        }
        return totalWeight;
    }

    public double getTotalPoints() {
        return this.totalPoints;
    }

    public void addRecyclingEvent(RecyclingEvent event) {
        this.events.add(event);
        this.totalPoints += event.getEcoPoints();
    }

    @Override
    public String toString() {
        return "Household(" + id + ")\n name: " + name + ", adresse: " + adresse + ", joiningDate: " + joiningDate;
    }

}
