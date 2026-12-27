package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class SalesScreen {

	private VBox root;
	private TableView<ObservableList<String>> table;

	private ComboBox<String> customerCombo;
	private ComboBox<String> productCombo;
	private ComboBox<String> branchCombo;

	private DatePicker fromDatePicker;
	private DatePicker toDatePicker;

	private TextField monthField;

	private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

	public SalesScreen() {
		createView();
	}

	private void createView() {

		root = new VBox(15);
		root.setPadding(new Insets(20));
		root.setStyle("-fx-background-color:#F7F3EC;");

		Label title = new Label("Sales Management");
		title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

		customerCombo = new ComboBox<>();
		customerCombo.setPromptText("Select Customer");
		customerCombo.setPrefWidth(170);

		productCombo = new ComboBox<>();
		productCombo.setPromptText("Select Product");
		productCombo.setPrefWidth(170);

		branchCombo = new ComboBox<>();
		branchCombo.setPromptText("Select branch");
		branchCombo.setPrefWidth(170);

		fromDatePicker = new DatePicker();
		fromDatePicker.setPromptText("From Date");

		toDatePicker = new DatePicker();
		toDatePicker.setPromptText("To Date");

		monthField = new TextField();
		monthField.setPromptText("Month 1-12");
		monthField.setPrefWidth(100);

		loadCustomers();
		loadProducts();
		loadbranches();

		Button customerSalesBtn = createButton("Customer Sales");
		customerSalesBtn.setPrefWidth(150);

		Button productCustomersBtn = createButton("Product Customers");
		productCustomersBtn.setPrefWidth(150);

		Button topCategoryBtn = createButton("Top Category");
		topCategoryBtn.setPrefWidth(150);

		Button highestbrancBtn = createButton("Highest branch");
		highestbrancBtn.setPrefWidth(150);

		Button showAllBtn = createButton("Show All");
		showAllBtn.setPrefWidth(150);

		customerSalesBtn.setOnAction(e -> showCustomerSales());
		productCustomersBtn.setOnAction(e -> showProductCustomers());
		topCategoryBtn.setOnAction(e -> showTopCategory());
		highestbrancBtn.setOnAction(e -> showHighestbranch());
		showAllBtn.setOnAction(e -> showAllSales());
		HBox inputsBox1 = new HBox(10);
		inputsBox1.setAlignment(Pos.CENTER_LEFT);
		inputsBox1.getChildren().addAll(new Label("Customer:"), customerCombo, new Label("Product:"), productCombo,
				new Label("Branch:"), branchCombo

		);
		HBox inputsBox2 = new HBox(10);
		inputsBox2.setAlignment(Pos.CENTER_LEFT);
		inputsBox2.getChildren().addAll(

				new Label("From:"), fromDatePicker, new Label("To:"), toDatePicker, new Label("Month:"), monthField);

		HBox buttonsBox = new HBox(10);
		buttonsBox.setAlignment(Pos.CENTER_LEFT);
		buttonsBox.getChildren().addAll(customerSalesBtn, productCustomersBtn, topCategoryBtn, highestbrancBtn,
				showAllBtn);
		table = new TableView<>();
		table.setPrefHeight(450);
		table.setStyle("-fx-background-color:white;");

		root.getChildren().addAll(title, inputsBox1, inputsBox2, buttonsBox, table);
		showAllSales();
	}

	private Button createButton(String text) {
		Button btn = new Button(text);
		btn.setPrefHeight(35);
		btn.setStyle("-fx-background-color:#2E7D32;" + "-fx-text-fill:white;" + "-fx-font-weight:bold;");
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

			TableColumn<ObservableList<String>, String> column = new TableColumn<>(metaData.getColumnName(i));

			column.setCellValueFactory(
					data -> new javafx.beans.property.SimpleStringProperty(data.getValue().get(columnIndex)));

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

	private void loadCustomers() {

		ObservableList<String> customers = FXCollections.observableArrayList();

		String sql = "SELECT Customer_ID, Name FROM Customer";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				customers.add(rs.getInt("Customer_ID") + " - " + rs.getString("Name"));
			}

			customerCombo.setItems(customers);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void loadProducts() {

		ObservableList<String> products = FXCollections.observableArrayList();

		String sql = "SELECT Product_ID, Product_Name FROM Product";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				products.add(rs.getInt("Product_ID") + " - " + rs.getString("Product_Name"));
			}

			productCombo.setItems(products);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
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

	private int getSelectedId(ComboBox<String> combo, String message) {

		String selected = combo.getValue();

		if (selected == null) {
			showAlert(message);
			return -1;
		}

		return Integer.parseInt(selected.split(" - ")[0]);
	}

	private String getSelectedName(ComboBox<String> combo, String message) {

		String selected = combo.getValue();

		if (selected == null) {
			showAlert(message);
			return null;
		}

		return selected.substring(selected.indexOf(" - ") + 3);
	}

	private void showAllSales() {

		String sql = """
				SELECT s.Sales_ID,
				       c.Name AS Customer_Name,
				       e.Name AS employee_Name,
				       b.branch_Name,
				       s.Sale_Date,
				       s.Total_Amount
				FROM Sales s
				JOIN Customer c ON s.Customer_ID = c.Customer_ID
				JOIN employee e ON s.employee_ID = e.employee_ID
				 JOIN branch b ON s.branch_ID = b.branch_ID
				ORDER BY s.Sale_Date
				""";

		executeQuery(sql);
	}

	private void showCustomerSales() {

		int customerId = getSelectedId(customerCombo, "Please select a customer.");

		if (customerId == -1)
			return;

		String sql = """
				SELECT c.Name AS Customer_Name,
				       e.Name AS employee_Name,
				       s.Sales_ID,
				       s.Sale_Date,
				       p.Product_Name,
				       sd.Quantity,
				       sd.UnitPrice
				FROM Customer c
				JOIN Sales s ON c.Customer_ID = s.Customer_ID
				JOIN employee e ON s.employee_ID = e.employee_ID
				JOIN SaleDetails sd ON s.Sales_ID = sd.Sale_ID
				JOIN Product p ON sd.Product_ID = p.Product_ID
				WHERE c.Customer_ID = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, customerId);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showProductCustomers() {

		String productName = getSelectedName(productCombo, "Please select a product.");

		if (productName == null)
			return;

		int branchId = getSelectedId(branchCombo, "Please select a branch.");

		if (branchId == -1)
			return;

		String sql = """
				SELECT DISTINCT c.Name AS Customer_Name
				FROM Customer c
				JOIN Sales s ON c.Customer_ID = s.Customer_ID
				JOIN SaleDetails sd ON s.Sales_ID = sd.Sale_ID
				JOIN Product p ON sd.Product_ID = p.Product_ID
				WHERE p.Product_Name = ?
				AND s.branch_ID = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, productName);
			ps.setInt(2, branchId);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showTopCategory() {

		if (fromDatePicker.getValue() == null || toDatePicker.getValue() == null) {
			showAlert("Please select from and to dates.");
			return;
		}

		String sql = """
				SELECT c.Category_Name,
				       SUM(sd.Quantity) AS Total_Sold
				FROM Category c
				JOIN Product p ON c.Category_ID = p.Category_ID
				JOIN SaleDetails sd ON p.Product_ID = sd.Product_ID
				JOIN Sales s ON sd.Sale_ID = s.Sales_ID
				WHERE s.Sale_Date BETWEEN ? AND ?
				GROUP BY c.Category_Name
				ORDER BY Total_Sold DESC
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDate(1, Date.valueOf(fromDatePicker.getValue()));
			ps.setDate(2, Date.valueOf(toDatePicker.getValue()));
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showHighestbranch() {

		String text = monthField.getText().trim();

		if (text.isEmpty()) {
			showAlert("Please enter month number.");
			return;
		}

		int month;

		try {
			month = Integer.parseInt(text);
		} catch (NumberFormatException e) {
			showAlert("Month must be a number.");
			return;
		}

		if (month < 1 || month > 12) {
			showAlert("Month must be between 1 and 12.");
			return;
		}

		String sql = """
				SELECT b.branch_Name,
				       SUM(s.Total_Amount) AS Total_Sales
				 FROM branch b
				JOIN Sales s ON b.branch_ID = s.branch_ID
				WHERE MONTH(s.Sale_Date) = ?
				GROUP BY b.branch_Name
				ORDER BY Total_Sales DESC
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, month);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void executeQuery(String sql) {

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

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