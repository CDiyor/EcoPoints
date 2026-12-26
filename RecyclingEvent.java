import java.time.LocalDate;

public class RecyclingEvent {
    private String materialType; // plastic,glass,metal,paper
    private double weight;// kg
    private LocalDate dateOfRecycling;
    private double ecoPoints;

    public RecyclingEvent(String materialType, double weight) {
        this.materialType = materialType;
        this.weight = weight;
        this.dateOfRecycling = LocalDate.now();
        this.ecoPoints = weight * 10;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LocalDate getDateOfRecycling() {
        return dateOfRecycling;
    }

    public void setDateOfRecycling(LocalDate dateOfRecycling) {
        this.dateOfRecycling = dateOfRecycling;
    }

    public double getEcoPoints() {
        return ecoPoints;
    }

    public void setEcoPoints(double ecoPoints) {
        this.ecoPoints = ecoPoints;
    }

    @Override
    public String toString() {
        return "RecyclingEvent: materialType: " + materialType + ", weight: " + weight + ", dateOfRecycling:"
                + dateOfRecycling + ", ecoPoints earned: " + ecoPoints;
    }

}
