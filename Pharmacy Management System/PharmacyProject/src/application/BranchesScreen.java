package application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class BranchesScreen {

    private VBox root;
    private TableView<ObservableList<String>> table;
    private ComboBox<String> locationCombo;

    private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

    public BranchesScreen() {
        createView();
    }

    private void createView() {

        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color:#F7F3EC;");

        Label title = new Label("Branch Management");
        title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

        locationCombo = new ComboBox<>();
        locationCombo.setPromptText("Select Location");
        locationCombo.setPrefWidth(200);
        loadLocations();

        Button searchBtn = createButton("Search");
        searchBtn.setPrefWidth(160);

        Button showAllBtn = createButton("Show All");
        showAllBtn.setPrefWidth(160);

        Button sortBtn = createButton("Sort by Name");
        sortBtn.setPrefWidth(160);

        Button countBtn = createButton("Employees Count");
        countBtn.setPrefWidth(160);

        Button avgBtn = createButton("Average Salary");
        avgBtn.setPrefWidth(160);

        searchBtn.setOnAction(e -> searchbranchesByCity());
        showAllBtn.setOnAction(e -> showAllbranches());
        sortBtn.setOnAction(e -> sortbranchesByName());
        countBtn.setOnAction(e -> showemployeesCount());
        avgBtn.setOnAction(e -> showAverageSalary());

        HBox locationBox = new HBox(10);
        locationBox.setAlignment(Pos.CENTER_LEFT);
        locationBox.getChildren().addAll(
                new Label("Location:"),
                locationCombo
        );

        HBox buttonsBox = new HBox(10);
        buttonsBox.setAlignment(Pos.CENTER_LEFT);
        buttonsBox.getChildren().addAll(
                searchBtn,
                showAllBtn,
                sortBtn,
                countBtn,
                avgBtn
        );

        table = new TableView<>();
        table.setPrefHeight(450);
        table.setStyle("-fx-background-color:white;");

        root.getChildren().addAll(
                title,
                locationBox,
                buttonsBox,
                table
        );

        showAllbranches();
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

    private void loadLocations() {

        ObservableList<String> locations = FXCollections.observableArrayList();

        String sql = """
                SELECT DISTINCT Location
                FROM branch
                ORDER BY Location
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                locations.add(rs.getString("Location"));
            }

            locationCombo.setItems(locations);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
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

    private void searchbranchesByCity() {

        String location = locationCombo.getValue();

        if (location == null) {
            showAlert("Please select a location.");
            return;
        }

        String sql = """
                SELECT *
                FROM branch
                WHERE Location = ?
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, location);

            ResultSet rs = ps.executeQuery();
            fillTable(rs);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void showAllbranches() {

        String sql = """
                SELECT Branch_ID, Branch_Name, Location
                FROM branch
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            fillTable(rs);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void sortbranchesByName() {

        String sql = """
                SELECT Branch_ID, Branch_Name, Location
                FROM branch
                ORDER BY Branch_Name
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            fillTable(rs);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void showemployeesCount() {

        String sql = """
                SELECT b.Branch_ID,
                       b.Branch_Name,
                       COUNT(e.Employee_ID) AS Total_Employees
                FROM branch b
                LEFT JOIN employee e
                       ON b.Branch_ID = e.Branch_ID
                GROUP BY b.Branch_ID, b.Branch_Name
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            fillTable(rs);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void showAverageSalary() {

        String sql = """
                SELECT b.Branch_ID,
                       b.Branch_Name,
                       AVG(e.Salary) AS Average_Salary
                FROM branch b
                LEFT JOIN employee e
                       ON b.Branch_ID = e.Branch_ID
                GROUP BY b.Branch_ID, b.Branch_Name
                """;

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            fillTable(rs);

        } catch (SQLException e) {
            showAlert(e.getMessage());
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Database Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public VBox getView() {
        return root;
    }
}