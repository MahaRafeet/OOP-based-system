public class ChypreFrenchPerfume extends FrenchPerfume {
    private double oakmossConcentration;
    private String topNotes;
    private int patchouliIntensity;

    // Constructor (optional)
    public ChypreFrenchPerfume() {
        super(); // calls the constructor of FrenchPerfume
    }

    // Getters and Setters
    public double getOakmossConcentration() {
        return oakmossConcentration;
    }

    public void setOakmossConcentration(double oakmossConcentration) {
        this.oakmossConcentration = oakmossConcentration;
    }

    public String getTopNotes() {
        return topNotes;
    }

    public void setTopNotes(String topNotes) {
        this.topNotes = topNotes;
    }

    public int getPatchouliIntensity() {
        return patchouliIntensity;
    }

    public void setPatchouliIntensity(int patchouliIntensity) {
        this.patchouliIntensity = patchouliIntensity;
    }
    // toString method for printing
    @Override
    public String toString() {
        return super.toString() +
                "\nOakmoss Concentration: " + oakmossConcentration +
                "\nTop Notes: " + topNotes +
                "\nPatchouli Intensity: " + patchouliIntensity;
    }
}
