public class OudBasedArabicPerfume extends ArabicPerfume {
    private String oudOrigin;         // e.g., Cambodian, Indian
    private String incenseNotes;      // e.g., smoky, resinous
    private double oilConcentration;  // e.g., 25.5%

    public String getOudOrigin() {
        return oudOrigin;
    }

    public void setOudOrigin(String oudOrigin) {
        this.oudOrigin = oudOrigin;
    }

    public String getIncenseNotes() {
        return incenseNotes;
    }

    public void setIncenseNotes(String incenseNotes) {
        this.incenseNotes = incenseNotes;
    }

    public double getOilConcentration() {
        return oilConcentration;
    }

    public void setOilConcentration(double oilConcentration) {
        this.oilConcentration = oilConcentration;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nOud Origin: " + oudOrigin +
                "\nIncense Notes: " + incenseNotes +
                "\nOil Concentration: " + oilConcentration + "%";
    }
}
