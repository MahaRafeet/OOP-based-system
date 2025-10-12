public class MuskBasedArabicPerfume extends ArabicPerfume {
    private String muskType;                  // e.g., white musk
    private String animalicNotes;             // e.g., intense, deep
    private String layeringRecommendation;    // e.g., pair with oud

    public String getMuskType() {
        return muskType;
    }

    public void setMuskType(String muskType) {
        this.muskType = muskType;
    }

    public String getAnimalicNotes() {
        return animalicNotes;
    }

    public void setAnimalicNotes(String animalicNotes) {
        this.animalicNotes = animalicNotes;
    }

    public String getLayeringRecommendation() {
        return layeringRecommendation;
    }

    public void setLayeringRecommendation(String layeringRecommendation) {
        this.layeringRecommendation = layeringRecommendation;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nMusk Type: " + muskType +
                "\nAnimalic Notes: " + animalicNotes +
                "\nLayering Recommendation: " + layeringRecommendation;
    }
}
