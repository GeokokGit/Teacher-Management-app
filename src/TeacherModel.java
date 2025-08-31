import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;

public class TeacherModel {
    private final IntegerProperty id = new SimpleIntegerProperty(this, "id");
    private final StringProperty fname = new SimpleStringProperty(this, "fname");
    private final StringProperty lname = new SimpleStringProperty(this, "lname");

    public TeacherModel(int id, String fname, String lname) {
        this.id.set(id);
        this.fname.set(fname);
        this.lname.set(lname);
    }

    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }

    public String getFname() { return fname.get(); }
    public void setFname(String fname) { this.fname.set(fname); }
    public StringProperty fnameProperty() { return fname; }

    public String getLname() { return lname.get(); }
    public void setLname(String lname) { this.lname.set(lname); }
    public StringProperty lnameProperty() { return lname; }
}