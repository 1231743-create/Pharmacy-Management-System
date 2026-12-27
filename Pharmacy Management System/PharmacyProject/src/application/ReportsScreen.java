package application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.*;

public class ReportsScreen {

    private VBox root;
    private TableView<ObservableList<String>> table;
    private ComboBox<String> reportCombo;

    private final String URL =  "jdbc:mysql://localhost:3306/PharmacyProject";
    private final String USER = "root";
    private final String PASSWORD = "1231743";

    public ReportsScreen() {
        createView();
    }

    private void createView() {

        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color:#F7F3EC;");

        Label title = new Label("Reports");
        title.setStyle(
                "-fx-font-size:24px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#2E7D32;"
        );

        reportCombo = new ComboBox<>();

        reportCombo.setItems(FXCollections.observableArrayList(
                "Average Salary Per branch",
                "employee Count Per branch",
                "Supplier Statistics",
                "Low Stock Report",
                "Unsold Products",
                "Expiry Report"
        ));

        reportCombo.setPromptText("Select Report");

        Button runBtn = new Button("Run Report");

        runBtn.setStyle(
                "-fx-background-color:#2E7D32;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
        );

        runBtn.setOnAction(e -> runReport());

        table = new TableView<>();
        table.setPrefHeight(500);

        root.getChildren().addAll(
                title,
                reportCombo,
                runBtn,
                table
        );
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private void runReport() {

        String report = reportCombo.getValue();

        if (report == null)
            return;

        switch (report) {

            case "Average Salary Per branch":
                averageSalaryReport();
                break;

            case "employee Count Per branch":
                employeeCountReport();
                break;

            case "Supplier Statistics":
                supplierStatisticsReport();
                break;

            case "Low Stock Report":
                lowStockReport();
                break;

            case "Unsold Products":
                unsoldProductsReport();
                break;

            case "Expiry Report":
                expiryReport();
                break;
        }
    }

    private void averageSalaryReport() {

        String sql = """
                SELECT b.branch_Name,
                       AVG(e.Salary) AS Average_Salary
                FROM employee e
                 JOIN branch b
                ON e.branch_ID = b.branch_ID
                GROUP BY b.branch_Name
                """;

        executeQuery(sql);
    }

    private void employeeCountReport() {

        String sql = """
                SELECT b.branch_Name,
                       COUNT(e.employee_ID) AS Total_employees
                 FROM branch b
                LEFT JOIN employee e
                ON b.branch_ID = e.branch_ID
                GROUP BY b.branch_Name
                """;

        executeQuery(sql);
    }

    private void supplierStatisticsReport() {

        String sql = """
                SELECT s.Supplier_Name,
                       COUNT(DISTINCT sp.Product_ID)
                       AS Total_Medicines
                FROM Supplier s
                JOIN Supply sp
                ON s.Supplier_ID = sp.Supplier_ID
                GROUP BY s.Supplier_Name
                """;

        executeQuery(sql);
    }

    private void lowStockReport() {

        String sql = """
                SELECT p.Product_Name,
                       i.Quantity
                FROM Product p
                JOIN Inventory i
                ON p.Product_ID = i.Product_ID
                WHERE i.Quantity < 20
                """;

        executeQuery(sql);
    }

    private void unsoldProductsReport() {

        String sql = """
                SELECT p.Product_ID,
                       p.Product_Name
                FROM Product p
                WHERE NOT EXISTS
                (
                    SELECT *
                    FROM SaleDetails sd
                    WHERE sd.Product_ID = p.Product_ID
                )
                """;

        executeQuery(sql);
    }

    private void expiryReport() {

        String sql = """
                SELECT p.Product_Name,
                       b.Expiry_Date
                FROM Product p
                JOIN Batch b
                ON p.Product_ID = b.Product_ID
                ORDER BY b.Expiry_Date
                """;

        executeQuery(sql);
    }

    private void executeQuery(String sql) {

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
                    ));

            column.setPrefWidth(180);

            table.getColumns().add(column);
        }

        ObservableList<ObservableList<String>> data =
                FXCollections.observableArrayList();

        while (rs.next()) {

            ObservableList<String> row =
                    FXCollections.observableArrayList();

            for (int i = 1; i <= cols; i++)
                row.add(rs.getString(i));

            data.add(row);
        }

        table.setItems(data);
    }

    private void showAlert(String message) {

        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setContentText(message);
        alert.showAndWait();
    }

    public VBox getView() {
        return root;
    }
}