public class ArabicPerfume extends Perfume{
    private String oudType;
    private boolean isAlcoholFree;

    public String getOudType() {
        return oudType;
    }

    public void setOudType(String oudType) {
        this.oudType = oudType;
    }

    public boolean isAlcoholFree() {
        return isAlcoholFree;
    }

    public void setAlcoholFree(boolean alcoholFree) {
        isAlcoholFree = alcoholFree;
    }
    @Override
    public String toString() {
        return "Arabic Perfume Details:" +
                "\nID: " + getId() +
                "\nOud Type: " + oudType +
                "\nAlcohol Free: " + (isAlcoholFree ? "Yes" : "No");
    }

}
