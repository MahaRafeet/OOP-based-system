import java.util.List;

public class Perfume {

    private String name;
    private Integer id;
    private Integer volume;
    private String concentration;
    private List<String> notes;

    public Perfume() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<String> getNotes() {
        return notes;
    }

    public void setNotes(List<String> notes) {
        this.notes = notes;
    }

    public String getConcentration() {
        return concentration;
    }

    public void setConcentration(String concentration) {
        this.concentration = concentration;
    }

    public Integer getVolume() {
        return volume;
    }

    public void setVolume(Integer volume) {
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Perfume Details:" +
                "\nID: " + id +
                "\nName: " + name +
                "\nVolume: " + volume + "ml" +
                "\nConcentration: " + concentration +
                "\nNotes: " + String.join(", ", notes);
    }
}

