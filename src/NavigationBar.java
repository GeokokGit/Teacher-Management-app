import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class NavigationBar extends HBox {
    public NavigationBar(Runnable backAction, Runnable forwardAction) {
        super(10);
        this.setAlignment(Pos.CENTER);

        Button backArrow = new Button("←");
        backArrow.setPrefWidth(50);
        backArrow.setOnAction(e -> backAction.run());

        Button forwardArrow = new Button("→");
        forwardArrow.setPrefWidth(50);
        forwardArrow.setOnAction(e -> forwardAction.run());

        this.getChildren().addAll(backArrow, forwardArrow);
    }
}