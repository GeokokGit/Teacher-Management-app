import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class IntermediateForm {
    private VBox pane;

    public IntermediateForm() {
        pane = new VBox(20);
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(20));

        Label title = new Label("Teacher Operations");
        title.setFont(new Font("Arial", 20));


        Button insertBtn = new Button("Insert New Teacher");
        insertBtn.setPrefWidth(200);
        insertBtn.setOnAction(e -> {
            TeacherEntryForm entryForm = new TeacherEntryForm();
            Main.getPrimaryStage().getScene().setRoot(entryForm.getPane());
        });


        Button updateDeleteBtn = new Button("Update/Delete Teacher");
        updateDeleteBtn.setPrefWidth(200);
        updateDeleteBtn.setOnAction(e -> {
            UpdateDeleteForm updateForm = new UpdateDeleteForm();
            Main.getPrimaryStage().getScene().setRoot(updateForm.getPane());
        });


        Button backArrow = new Button("←");
        backArrow.setOnAction(e -> Main.getPrimaryStage().getScene().setRoot(new InitialForm().getPane()));

        Button forwardArrow = new Button("→");
        forwardArrow.setOnAction(e -> {
            TeacherEntryForm entryForm = new TeacherEntryForm();
            Main.getPrimaryStage().getScene().setRoot(entryForm.getPane());
        });

        HBox navBar = new HBox(10, backArrow, forwardArrow);
        navBar.setAlignment(Pos.CENTER);

        pane.getChildren().addAll(title, insertBtn, updateDeleteBtn, navBar);
    }

    public Pane getPane() {
        return pane;
    }
}
