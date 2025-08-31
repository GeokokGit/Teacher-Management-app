import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class TeacherEntryForm {
    private VBox pane;

    public TeacherEntryForm() {
        pane = new VBox(15);
        pane.setAlignment(Pos.TOP_CENTER);
        pane.setPadding(new Insets(20, 20, 40, 20));

        Label title = new Label("Insert New Teacher");
        title.setFont(new Font("Arial", 20));

        TextField idField = new TextField();
        idField.setPromptText("Teacher ID (Auto)");
        idField.setDisable(true);  // ID is auto-generated

        TextField fnameField = new TextField();
        fnameField.setPromptText("First Name");

        TextField lnameField = new TextField();
        lnameField.setPromptText("Last Name");

        Button saveBtn = new Button("Save");
        saveBtn.setPrefWidth(100);
        saveBtn.setOnAction(e -> {
            if (fnameField.getText().isEmpty() || lnameField.getText().isEmpty()) {
                showAlert("Error", "Please fill in both first and last name");
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {

                String checkSql = "SELECT * FROM teachers WHERE teacher_fname=? AND teacher_lname=?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, fnameField.getText());
                checkStmt.setString(2, lnameField.getText());
                if (checkStmt.executeQuery().next()) {
                    showAlert("Error", "A teacher with this name already exists!");
                    return;
                }

                String sql = "INSERT INTO teachers (teacher_fname, teacher_lname) VALUES (?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, fnameField.getText());
                stmt.setString(2, lnameField.getText());
                stmt.executeUpdate();
                showAlert("Success", "Teacher inserted successfully!");


                fnameField.clear();
                lnameField.clear();
            } catch (Exception ex) {
                showAlert("Error", "Connection with database failed");
            }
        });


        Button backArrow = new Button("←");
        backArrow.setOnAction(e -> Main.getPrimaryStage().getScene().setRoot(new IntermediateForm().getPane()));

        Button forwardArrow = new Button("→");
        forwardArrow.setOnAction(e -> Main.getPrimaryStage().getScene().setRoot(new UpdateDeleteForm().getPane()));

        HBox navBar = new HBox(10, backArrow, forwardArrow);
        navBar.setAlignment(Pos.CENTER);

        pane.getChildren().addAll(title, idField, fnameField, lnameField, saveBtn, navBar);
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