public class SpicyArabicPerfume extends ArabicPerfume {
    private String dominantSpice;   // Main spice note (e.g., saffron, cardamom, clove)
    private int warmthLevel;        // Degree of warmth (e.g., from 1 to 10)
    private boolean attarPurity;    // true if it is pure attar oil, false otherwise


    // Getter and Setter for dominantSpice
    public String getDominantSpice() {
        return dominantSpice;
    }

    public void setDominantSpice(String dominantSpice) {
        this.dominantSpice = dominantSpice;
    }

    // Getter and Setter for warmthLevel
    public int getWarmthLevel() {
        return warmthLevel;
    }

    public void setWarmthLevel(int warmthLevel) {
        this.warmthLevel = warmthLevel;
    }

    // Getter and Setter for attarPurity
    public boolean isAttarPurity() {
        return attarPurity;
    }

    public void setAttarPurity(boolean attarPurity) {
        this.attarPurity = attarPurity;
    }

    // toString() method for easy display
    @Override
    public String toString() {
        return super.toString() +
                "\nDominant Spice: " + dominantSpice +
                "\nWarmth Level: " + warmthLevel +
                "\nAttar Purity: " + (attarPurity ? "Yes" : "No");
    }
}
