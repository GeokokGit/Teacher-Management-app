import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateDeleteForm {
    private VBox pane;

    public UpdateDeleteForm() {
        pane = new VBox(15);
        pane.setAlignment(Pos.TOP_CENTER);
        pane.setPadding(new Insets(20));

        Label title = new Label("Update / Delete Teacher");
        title.setFont(new Font("Arial", 20));


        TextField searchField = new TextField();
        searchField.setPromptText("Enter Last Name to search");

        Button searchBtn = new Button("Search");
        HBox searchBox = new HBox(10, searchField, searchBtn);
        searchBox.setAlignment(Pos.CENTER);


        TextField idField = new TextField();
        idField.setPromptText("Teacher ID");
        idField.setDisable(true);

        TextField fnameField = new TextField();
        fnameField.setPromptText("First Name");

        TextField lnameField = new TextField();
        lnameField.setPromptText("Last Name");

        Button updateBtn = new Button("Update");
        Button deleteBtn = new Button("Delete");

        HBox actionButtons = new HBox(10, updateBtn, deleteBtn);
        actionButtons.setAlignment(Pos.CENTER);


        TableView<TeacherModel> table = new TableView<>();
        TableColumn<TeacherModel, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<TeacherModel, String> fnameCol = new TableColumn<>("First Name");
        fnameCol.setCellValueFactory(new PropertyValueFactory<>("fname"));

        TableColumn<TeacherModel, String> lnameCol = new TableColumn<>("Last Name");
        lnameCol.setCellValueFactory(new PropertyValueFactory<>("lname"));

        table.getColumns().addAll(idCol, fnameCol, lnameCol);
        table.setPrefHeight(150);


        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                idField.setText(String.valueOf(newSelection.getId()));
                fnameField.setText(newSelection.getFname());
                lnameField.setText(newSelection.getLname());
            }
        });


        searchBtn.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "SELECT * FROM teachers WHERE teacher_lname=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, searchField.getText());
                ResultSet rs = stmt.executeQuery();

                ObservableList<TeacherModel> teachers = FXCollections.observableArrayList();
                while (rs.next()) {
                    teachers.add(new TeacherModel(
                            rs.getInt("teacher_id"),
                            rs.getString("teacher_fname"),
                            rs.getString("teacher_lname")
                    ));
                }

                if (teachers.isEmpty()) {
                    showAlert("Not Found", "No teacher found with last name: " + searchField.getText());
                    table.setItems(FXCollections.observableArrayList());
                } else {
                    table.setItems(teachers);
                }

            } catch (Exception ex) {
                showAlert("Error", "Connection with database failed");
            }
        });


        updateBtn.setOnAction(e -> {
            if (fnameField.getText().isEmpty() || lnameField.getText().isEmpty()) {
                showAlert("Error", "Please fill in both first and last name");
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {

                String checkSql = "SELECT * FROM teachers WHERE teacher_fname=? AND teacher_lname=? AND teacher_id<>?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, fnameField.getText());
                checkStmt.setString(2, lnameField.getText());
                checkStmt.setInt(3, Integer.parseInt(idField.getText()));

                if (checkStmt.executeQuery().next()) {
                    showAlert("Error", "Another teacher with this name already exists!");
                    return;
                }


                String sql = "UPDATE teachers SET teacher_fname=?, teacher_lname=? WHERE teacher_id=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, fnameField.getText());
                stmt.setString(2, lnameField.getText());
                stmt.setInt(3, Integer.parseInt(idField.getText()));
                int rows = stmt.executeUpdate();

                if (rows > 0) showAlert("Success", "Teacher updated successfully!");
                else showAlert("Error", "Teacher not found!");
            } catch (Exception ex) {
                showAlert("Error", "Connection with database failed");
            }
        });

        deleteBtn.setOnAction(e -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this teacher?", ButtonType.YES, ButtonType.NO);
            confirm.showAndWait().ifPresent(response -> {
                if (response == ButtonType.YES) {
                    try (Connection conn = DBConnection.getConnection()) {
                        String sql = "DELETE FROM teachers WHERE teacher_id=?";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setInt(1, Integer.parseInt(idField.getText()));
                        int rows = stmt.executeUpdate();
                        if (rows > 0) showAlert("Success", "Teacher deleted successfully!");
                        else showAlert("Error", "Teacher not found!");
                    } catch (Exception ex) {
                        showAlert("Error", "Connection with database failed");
                    }
                }
            });
        });


        Button backArrow = new Button("←");
        backArrow.setOnAction(e -> Main.getPrimaryStage().getScene().setRoot(new IntermediateForm().getPane()));

        Button forwardArrow = new Button("→");
        forwardArrow.setOnAction(e -> Main.getPrimaryStage().getScene().setRoot(new TeacherEntryForm().getPane()));

        HBox navBar = new HBox(10, backArrow, forwardArrow);
        navBar.setAlignment(Pos.CENTER);


        pane.getChildren().addAll(title, searchBox, table, new Label("Selected Teacher Details:"), idField, fnameField, lnameField, actionButtons, navBar);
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