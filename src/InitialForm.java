import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;

public class InitialForm {
    private VBox pane;

    public InitialForm() {
        pane = new VBox(30);
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(20));

        Label title = new Label("Teacher Management System");
        title.setFont(new Font("Arial", 24));


        Button manageTeachersBtn = new Button("Manage Teachers");
        manageTeachersBtn.setPrefWidth(200);
        manageTeachersBtn.setOnAction(e -> {
            try (var conn = DBConnection.getConnection()) { // test connection
                IntermediateForm intermediateForm = new IntermediateForm();
                Main.getPrimaryStage().getScene().setRoot(intermediateForm.getPane());
            } catch (Exception ex) {
                showAlert("Error", "Connection with database failed");
            }
        });


        Button javaVersionBtn = new Button("Show Java Version");
        javaVersionBtn.setPrefWidth(200);
        javaVersionBtn.setOnAction(e -> {
            String version = System.getProperty("java.version");
            String vendor = System.getProperty("java.vendor");
            showAlert("Java Version", "Version: " + version + "\nVendor: " + vendor);
        });

        pane.getChildren().addAll(title, manageTeachersBtn, javaVersionBtn);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public Pane getPane() {
        return pane;
    }
}