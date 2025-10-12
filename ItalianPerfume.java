import java.util.List;

public class ItalianPerfume extends Perfume {
    private List<String> floralNotes;
    private String designerLabel;


    public List<String> getFloralNotes() {
        return floralNotes;
    }

    public void setFloralNotes(List<String> floralNotes) {
        this.floralNotes = floralNotes;
    }


    public String getDesignerLabel() {
        return designerLabel;
    }

    public void setDesignerLabel(String designerLabel) {
        this.designerLabel = designerLabel;
    }

    @Override
    public String toString() {
        return "Italian Perfume ID: " +getId()+
                "\nDesigner Label: " + designerLabel +
                "\nFloral Notes: " + floralNotes;
    }

}