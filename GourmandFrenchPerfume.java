import java.util.List;

public class GourmandFrenchPerfume extends FrenchPerfume {
    private List<String> edibleNotes;
    private int sweetnessLevel;
    private double projectionDistance;

    // Constructor
    public GourmandFrenchPerfume() {
        super(); // Calls FrenchPerfume constructor
    }

    // Getters and Setters
    public List<String> getEdibleNotes() {
        return edibleNotes;
    }

    public void setEdibleNotes(List<String> edibleNotes) {
        this.edibleNotes = edibleNotes;
    }

    public int getSweetnessLevel() {
        return sweetnessLevel;
    }

    public void setSweetnessLevel(int sweetnessLevel) {
        this.sweetnessLevel = sweetnessLevel;
    }

    public double getProjectionDistance() {
        return projectionDistance;
    }

    public void setProjectionDistance(double projectionDistance) {
        this.projectionDistance = projectionDistance;
    }

    // toString() for easy display
    @Override
    public String toString() {
        return super.toString() +
                "\nEdible Notes: " + String.join(", ", edibleNotes) +
                "\nSweetness Level: " + sweetnessLevel +
                "\nProjection Distance: " + projectionDistance + " meters";
    }
}
