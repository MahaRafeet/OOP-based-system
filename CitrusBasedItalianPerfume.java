public class CitrusBasedItalianPerfume extends ItalianPerfume{
    private String citrusVariety;
    private Integer longevityHours;
    private Integer sillageIntensity;

    public int getSillageIntensity() {
        return sillageIntensity;
    }

    public void setSillageIntensity(int sillageIntensity) {
        this.sillageIntensity = sillageIntensity;
    }

    public int getLongevityHours() {
        return longevityHours;
    }

    public void setLongevityHours(int longevityHours) {
        this.longevityHours = longevityHours;
    }

    public String getCitrusVariety() {
        return citrusVariety;
    }

    public void setCitrusVariety(String citrusVariety) {
        this.citrusVariety = citrusVariety;
    }
}
