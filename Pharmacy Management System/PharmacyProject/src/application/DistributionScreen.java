package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class DistributionScreen {

    private VBox root;
    private TableView<ObservableList<String>> table;

    private ComboBox<String> branchCombo;
    private DatePicker datePicker;

    private final String URL =  "jdbc:mysql://localhost:3306/PharmacyProject";
    private final String USER = "root";
    private final String PASSWORD = "1231743";

    public DistributionScreen() {
        createView();
    }

    private void createView() {

        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color:#F7F3EC;");

        Label title = new Label("Distribution Management");
        title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

        branchCombo = new ComboBox<>();
        branchCombo.setPromptText("Select branch");
        branchCombo.setPrefWidth(170);
        loadbranches();

        datePicker = new DatePicker();
        datePicker.setPromptText("Select Date");

        Button byBranchBtn = createButton("By Branch");      
        byBranchBtn.setPrefWidth(150);
        
        Button byDateBtn = createButton("By Date");
        byDateBtn.setPrefWidth(150);

        Button totalBtn = createButton("Total Distributed");
        totalBtn.setPrefWidth(150);

        Button detailsBtn = createButton("Details");
        detailsBtn.setPrefWidth(150);

        Button showAllBtn = createButton("Show All");
        showAllBtn.setPrefWidth(150);


        byBranchBtn.setOnAction(e -> showDistributionsBybranch());
        byDateBtn.setOnAction(e -> showDistributionsByDate());
        totalBtn.setOnAction(e -> showTotalDistributed());
        detailsBtn.setOnAction(e -> showDistributionDetails());
        showAllBtn.setOnAction(e -> showAllDistributions());


        HBox inputsBox = new HBox(10);
        inputsBox.setAlignment(Pos.CENTER_LEFT);
        inputsBox.getChildren().addAll(
                new Label("Branch:"), branchCombo,
                new Label("Date:"), datePicker
        );

        HBox buttonsBox = new HBox(10);
        buttonsBox.setAlignment(Pos.CENTER_LEFT);
        buttonsBox.getChildren().addAll(
                byBranchBtn,
                byDateBtn,
                totalBtn,
                detailsBtn,
                showAllBtn
        );

        table = new TableView<>();
        table.setPrefHeight(450);
        table.setStyle("-fx-background-color:white;");

        root.getChildren().addAll(
                title,
                inputsBox,
                buttonsBox,
                table
        );
        showAllDistributions();
    }

    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefHeight(35);
        btn.setStyle(
                "-fx-background-color:#2E7D32;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
        );
        return btn;
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private void fillTable(ResultSet rs) throws SQLException {

        table.getColumns().clear();
        table.getItems().clear();

        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        for (int i = 1; i <= columnCount; i++) {
            final int columnIndex = i - 1;

            TableColumn<ObservableList<String>, String> column =
                    new TableColumn<>(metaData.getColumnName(i));

            column.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleStringProperty(
                            data.getValue().get(columnIndex)
                    )
            );

            column.setPrefWidth(160);
            table.getColumns().add(column);
        }

        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();

        while (rs.next()) {
            ObservableList<String> row = FXCollections.observableArrayList();

            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getString(i));
            }

            data.add(row);
        }

        table.setItems(data);
    }

    private void loadbranches() {

        ObservableList<String> branches = FXCollections.observableArrayList();

        String sql = "SELECT branch_ID, branch_Name FROM branch";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                branches.add(rs.getInt("branch_ID") + " - " + rs.getString("branch_Name"));
            }

            branchCombo.setItems(branches);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private int getSelectedbranchId() {

        String selected = branchCombo.getValue();

        if (selected == null) {
            showAlert("Please select a branch.");
            return -1;
        }

        return Integer.parseInt(selected.split(" - ")[0]);
    }

    private void showAllDistributions() {

        String sql = """
                SELECT d.Distribution_ID,
                       b.branch_Name,
                       d.Distribution_Date
                FROM Distribution d
                 JOIN branch b ON d.branch_ID = b.branch_ID
                ORDER BY d.Distribution_Date
                """;

        executeQuery(sql);
    }

    private void showDistributionsBybranch() {

        int branchId = getSelectedbranchId();

        if (branchId == -1)
            return;

        String sql = """
                SELECT d.Distribution_ID,
                       b.branch_Name,
                       d.Distribution_Date
                FROM Distribution d
                 JOIN branch b ON d.branch_ID = b.branch_ID
                WHERE d.branch_ID = ?
                ORDER BY d.Distribution_Date
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, branchId);
            fillTable(ps.executeQuery());

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void showDistributionsByDate() {

        if (datePicker.getValue() == null) {
            showAlert("Please select a date.");
            return;
        }

        String sql = """
                SELECT d.Distribution_ID,
                       b.branch_Name,
                       d.Distribution_Date
                FROM Distribution d
                 JOIN branch b ON d.branch_ID = b.branch_ID
                WHERE d.Distribution_Date = ?
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(datePicker.getValue()));
            fillTable(ps.executeQuery());

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void showTotalDistributed() {

        String sql = """
                SELECT b.branch_Name,
                       SUM(dd.Quantity) AS Total_Quantity
                FROM Distribution d
                 JOIN branch b ON d.branch_ID = b.branch_ID
                JOIN DistributionDetails dd ON d.Distribution_ID = dd.Distribution_ID
                GROUP BY b.branch_Name
                """;

        executeQuery(sql);
    }

    private void showDistributionDetails() {

        String sql = """
                SELECT b.branch_Name,
                       p.Product_Name,
                       dd.Quantity,
                       d.Distribution_Date
                 FROM branch b
                JOIN Distribution d ON b.branch_ID = d.branch_ID
                JOIN DistributionDetails dd ON d.Distribution_ID = dd.Distribution_ID
                JOIN Product p ON dd.Product_ID = p.Product_ID
                ORDER BY d.Distribution_Date
                """;

        executeQuery(sql);
    }

    private void executeQuery(String sql) {

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            fillTable(ps.executeQuery());

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public VBox getView() {
        return root;
    }
}