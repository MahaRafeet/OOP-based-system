import java.util.List;

public class FrenchPerfume extends Perfume{

    private String fashionBrand;
    private List<String> citrusNote;

    public List<String> getCitrusNote() {
        return citrusNote;
    }

    public void setCitrusNote(List<String> citrusNote) {
        this.citrusNote = citrusNote;
    }

    public String getFashionBrand() {
        return fashionBrand;
    }

    public void setFashionBrand(String fashionBrand) {
        this.fashionBrand = fashionBrand;
    }
    @Override
    public String toString() {
        return "French Perfume Details:" +
                "\nID: " + getId() +
                "\nFashion Brand: " + fashionBrand +
                "\nCitrus Notes: " + citrusNote ;
    }

}
