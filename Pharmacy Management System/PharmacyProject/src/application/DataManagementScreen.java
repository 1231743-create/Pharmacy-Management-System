package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class DataManagementScreen {

    private VBox root;
    private TableView<ObservableList<String>> table;
    private ComboBox<String> tableCombo;

    private GridPane form;

    private Label l1, l2, l3, l4, l5, l6;
    private TextField f1, f2, f3, f4, f5, f6;

    private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

    public DataManagementScreen() {
        createView();
    }

    private void createView() {

        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color:#F7F3EC;");

        Label title = new Label("Data Management");
        title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

        tableCombo = new ComboBox<>();
        tableCombo.setPromptText("Select Table");
        tableCombo.setPrefWidth(220);
        tableCombo.setItems(FXCollections.observableArrayList(
                "Branch", "Employee", "Product", "Sales"
        ));

        tableCombo.setOnAction(e -> changeForm());

        HBox topBox = new HBox(10, new Label("Table:"), tableCombo);
        topBox.setAlignment(Pos.CENTER_LEFT);

        form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);

        l1 = new Label();
        l2 = new Label();
        l3 = new Label();
        l4 = new Label();
        l5 = new Label();
        l6 = new Label();

        f1 = new TextField();
        f2 = new TextField();
        f3 = new TextField();
        f4 = new TextField();
        f5 = new TextField();
        f6 = new TextField();

        form.add(l1, 0, 0); form.add(f1, 1, 0);
        form.add(l2, 0, 1); form.add(f2, 1, 1);
        form.add(l3, 0, 2); form.add(f3, 1, 2);
        form.add(l4, 2, 0); form.add(f4, 3, 0);
        form.add(l5, 2, 1); form.add(f5, 3, 1);
        form.add(l6, 2, 2); form.add(f6, 3, 2);

        Button addBtn = createButton("Add");
        Button updateBtn = createButton("Update");
        Button deleteBtn = createButton("Delete");
        Button clearBtn = createButton("Clear");
        Button showAllBtn = createButton("Show All");

        addBtn.setOnAction(e -> addRecord());
        updateBtn.setOnAction(e -> updateRecord());
        deleteBtn.setOnAction(e -> deleteRecord());
        clearBtn.setOnAction(e -> clearFields());
        showAllBtn.setOnAction(e -> showAll());

        HBox buttonsBox = new HBox(10, addBtn, updateBtn, deleteBtn, clearBtn, showAllBtn);
        buttonsBox.setAlignment(Pos.CENTER_LEFT);

        table = new TableView<>();
        table.setPrefHeight(380);
        table.setOnMouseClicked(e -> fillFieldsFromTable());

        root.getChildren().addAll(title, topBox, form, buttonsBox, table);

        tableCombo.setValue("Employee");
        changeForm();
    }

    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(120);
        btn.setPrefHeight(35);
        btn.setStyle("-fx-background-color:#2E7D32; -fx-text-fill:white; -fx-font-weight:bold;");
        return btn;
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private void changeForm() {

        clearFields();

        String selected = tableCombo.getValue();

        f1.setVisible(true); f2.setVisible(true); f3.setVisible(true);
        f4.setVisible(true); f5.setVisible(true); f6.setVisible(true);
        l1.setVisible(true); l2.setVisible(true); l3.setVisible(true);
        l4.setVisible(true); l5.setVisible(true); l6.setVisible(true);

        if (selected.equals("Branch")) {
            l1.setText("Branch_ID:");
            l2.setText("Branch_Name:");
            l3.setText("Location:");

            hideField4To6();
        }

        else if (selected.equals("Employee")) {
            l1.setText("Employee_ID:");
            l2.setText("Name:");
            l3.setText("Position:");
            l4.setText("Salary:");
            l5.setText("Phone:");
            l6.setText("Branch_ID:");
        }

        else if (selected.equals("Product")) {
            l1.setText("Product_ID:");
            l2.setText("Product_Name:");
            l3.setText("Expiry_Date:");
            l4.setText("Price:");
            l5.setText("Category_ID:");

            l6.setVisible(false);
            f6.setVisible(false);
        }

        else if (selected.equals("Sales")) {
            l1.setText("Sales_ID:");
            l2.setText("Sale_Date:");
            l3.setText("Total_Amount:");
            l4.setText("Customer_ID:");
            l5.setText("Employee_ID:");
            l6.setText("Branch_ID:");
        }

        showAll();
    }

    private void hideField4To6() {
        l4.setVisible(false);
        l5.setVisible(false);
        l6.setVisible(false);
        f4.setVisible(false);
        f5.setVisible(false);
        f6.setVisible(false);
    }

    private void addRecord() {

        String selected = tableCombo.getValue();

        try (Connection con = connect()) {

            PreparedStatement ps;

            if (selected.equals("Branch")) {
                ps = con.prepareStatement("INSERT INTO branch VALUES (?, ?, ?)");
                ps.setInt(1, Integer.parseInt(f1.getText()));
                ps.setString(2, f2.getText());
                ps.setString(3, f3.getText());
            }

            else if (selected.equals("Employee")) {
                ps = con.prepareStatement("INSERT INTO employee VALUES (?, ?, ?, ?, ?, ?)");
                ps.setInt(1, Integer.parseInt(f1.getText()));
                ps.setString(2, f2.getText());
                ps.setString(3, f3.getText());
                ps.setDouble(4, Double.parseDouble(f4.getText()));
                ps.setString(5, f5.getText());
                ps.setInt(6, Integer.parseInt(f6.getText()));
            }

            else if (selected.equals("Product")) {
                ps = con.prepareStatement("INSERT INTO product VALUES (?, ?, ?, ?, ?)");
                ps.setInt(1, Integer.parseInt(f1.getText()));
                ps.setString(2, f2.getText());
                ps.setDate(3, Date.valueOf(f3.getText()));
                ps.setDouble(4, Double.parseDouble(f4.getText()));
                ps.setInt(5, Integer.parseInt(f5.getText()));
            }

            else {
                ps = con.prepareStatement("INSERT INTO sales VALUES (?, ?, ?, ?, ?, ?)");
                ps.setInt(1, Integer.parseInt(f1.getText()));
                ps.setDate(2, Date.valueOf(f2.getText()));
                ps.setDouble(3, Double.parseDouble(f3.getText()));
                ps.setInt(4, Integer.parseInt(f4.getText()));
                ps.setInt(5, Integer.parseInt(f5.getText()));
                ps.setInt(6, Integer.parseInt(f6.getText()));
            }

            ps.executeUpdate();
            showAlert("Added successfully");
            showAll();
            clearFields();

        } catch (Exception e) {
            showAlert(e.getMessage());
        }
    }

    private void updateRecord() {

        String selected = tableCombo.getValue();

        try (Connection con = connect()) {

            PreparedStatement ps;

            if (selected.equals("Branch")) {
                ps = con.prepareStatement("UPDATE branch SET Branch_Name=?, Location=? WHERE Branch_ID=?");
                ps.setString(1, f2.getText());
                ps.setString(2, f3.getText());
                ps.setInt(3, Integer.parseInt(f1.getText()));
            }

            else if (selected.equals("Employee")) {
                ps = con.prepareStatement("UPDATE employee SET Name=?, Position=?, Salary=?, Phone=?, Branch_ID=? WHERE Employee_ID=?");
                ps.setString(1, f2.getText());
                ps.setString(2, f3.getText());
                ps.setDouble(3, Double.parseDouble(f4.getText()));
                ps.setString(4, f5.getText());
                ps.setInt(5, Integer.parseInt(f6.getText()));
                ps.setInt(6, Integer.parseInt(f1.getText()));
            }

            else if (selected.equals("Product")) {
                ps = con.prepareStatement("UPDATE product SET Product_Name=?, Expiry_Date=?, Price=?, Category_ID=? WHERE Product_ID=?");
                ps.setString(1, f2.getText());
                ps.setDate(2, Date.valueOf(f3.getText()));
                ps.setDouble(3, Double.parseDouble(f4.getText()));
                ps.setInt(4, Integer.parseInt(f5.getText()));
                ps.setInt(5, Integer.parseInt(f1.getText()));
            }

            else {
                ps = con.prepareStatement("UPDATE sales SET Sale_Date=?, Total_Amount=?, Customer_ID=?, Employee_ID=?, Branch_ID=? WHERE Sales_ID=?");
                ps.setDate(1, Date.valueOf(f2.getText()));
                ps.setDouble(2, Double.parseDouble(f3.getText()));
                ps.setInt(3, Integer.parseInt(f4.getText()));
                ps.setInt(4, Integer.parseInt(f5.getText()));
                ps.setInt(5, Integer.parseInt(f6.getText()));
                ps.setInt(6, Integer.parseInt(f1.getText()));
            }

            ps.executeUpdate();
            showAlert("Updated successfully");
            showAll();

        } catch (Exception e) {
            showAlert(e.getMessage());
        }
    }

    private void deleteRecord() {

        String selected = tableCombo.getValue();

        try (Connection con = connect()) {

            PreparedStatement ps;

            if (selected.equals("Branch")) {
                ps = con.prepareStatement("DELETE FROM branch WHERE Branch_ID=?");
            }

            else if (selected.equals("Employee")) {
                ps = con.prepareStatement("DELETE FROM employee WHERE Employee_ID=?");
            }

            else if (selected.equals("Product")) {
                ps = con.prepareStatement("DELETE FROM product WHERE Product_ID=?");
            }

            else {
                ps = con.prepareStatement("DELETE FROM sales WHERE Sales_ID=?");
            }

            ps.setInt(1, Integer.parseInt(f1.getText()));
            ps.executeUpdate();

            showAlert("Deleted successfully");
            showAll();
            clearFields();

        } catch (Exception e) {
            showAlert("Cannot delete this record. It may be used in another table.");
        }
    }

    private void showAll() {

        String selected = tableCombo.getValue();
        String sql;

        if (selected.equals("Branch")) {
            sql = "SELECT Branch_ID, Branch_Name, Location FROM branch";
        } else if (selected.equals("Employee")) {
            sql = "SELECT Employee_ID, Name, Position, Salary, Phone, Branch_ID FROM employee";
        } else if (selected.equals("Product")) {
            sql = "SELECT Product_ID, Product_Name, Expiry_Date, Price, Category_ID FROM product";
        } else {
            sql = "SELECT Sales_ID, Sale_Date, Total_Amount, Customer_ID, Employee_ID, Branch_ID FROM sales";
        }

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            fillTable(rs);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void fillTable(ResultSet rs) throws SQLException {

        table.getColumns().clear();
        table.getItems().clear();

        ResultSetMetaData meta = rs.getMetaData();
        int cols = meta.getColumnCount();

        for (int i = 1; i <= cols; i++) {
            final int index = i - 1;

            TableColumn<ObservableList<String>, String> column =
                    new TableColumn<>(meta.getColumnName(i));

            column.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleStringProperty(
                            data.getValue().get(index)
                    )
            );

            column.setPrefWidth(150);
            table.getColumns().add(column);
        }

        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();

        while (rs.next()) {
            ObservableList<String> row = FXCollections.observableArrayList();

            for (int i = 1; i <= cols; i++) {
                row.add(rs.getString(i));
            }

            data.add(row);
        }

        table.setItems(data);
    }

    private void fillFieldsFromTable() {

        ObservableList<String> row = table.getSelectionModel().getSelectedItem();

        if (row == null)
            return;

        clearFields();

        if (row.size() > 0) f1.setText(row.get(0));
        if (row.size() > 1) f2.setText(row.get(1));
        if (row.size() > 2) f3.setText(row.get(2));
        if (row.size() > 3) f4.setText(row.get(3));
        if (row.size() > 4) f5.setText(row.get(4));
        if (row.size() > 5) f6.setText(row.get(5));
    }

    private void clearFields() {
        f1.clear();
        f2.clear();
        f3.clear();
        f4.clear();
        f5.clear();
        f6.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public VBox getView() {
        return root;
    }
}