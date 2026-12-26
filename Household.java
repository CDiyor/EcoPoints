import java.time.LocalDate;

public class Household {
    private String id;
    private String name;
    private String adresse;
    private LocalDate joiningDate;

    public Household(String id, String name, String adresse, LocalDate joiningDate) {
        this.id = id;
        this.name = name;
        this.adresse = adresse;
        this.joiningDate = joiningDate;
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

    @Override
    public String toString() {
        return "Household(" + id + ")\n name: " + name + ", adresse: " + adresse + ", joiningDate: " + joiningDate;
    }

}
