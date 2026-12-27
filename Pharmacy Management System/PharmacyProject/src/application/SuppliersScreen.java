package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class SuppliersScreen {

	private VBox root;
	private TableView<ObservableList<String>> table;

	private ComboBox<String> supplierCombo;
	private ComboBox<String> productCombo;
	private ComboBox<String> branchCombo;
	private TextField countField;

	private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

	public SuppliersScreen() {
		createView();
	}

	private void createView() {

		root = new VBox(15);
		root.setPadding(new Insets(20));
		root.setStyle("-fx-background-color:#F7F3EC;");

		Label title = new Label("Supplier Management");
		title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

		supplierCombo = new ComboBox<>();
		supplierCombo.setPromptText("Select Supplier");
		supplierCombo.setPrefWidth(170);

		productCombo = new ComboBox<>();
		productCombo.setPromptText("Select Product");
		productCombo.setPrefWidth(170);

		branchCombo = new ComboBox<>();
		branchCombo.setPromptText("Select branch");
		branchCombo.setPrefWidth(170);

		countField = new TextField();
		countField.setPromptText("Count >");
		countField.setPrefWidth(100);

		loadSuppliers();
		loadProducts();
		loadbranches();

		Button supplierProductsBtn = createButton("Supplier Products");
		supplierProductsBtn.setPrefWidth(140);
		Button productSuppliersBtn = createButton("Product Suppliers");
		productSuppliersBtn.setPrefWidth(140);
		Button statisticsBtn = createButton("Statistics");
		statisticsBtn.setPrefWidth(140);
		Button countGreaterBtn = createButton("Count >");
		countGreaterBtn.setPrefWidth(140);
		Button branchBtn = createButton("By branch");
		branchBtn.setPrefWidth(140);
		Button productBranchBtn = createButton("Product + branch");
		productBranchBtn.setPrefWidth(140);

		supplierProductsBtn.setOnAction(e -> showSupplierProducts());
		productSuppliersBtn.setOnAction(e -> showProductSuppliers());
		statisticsBtn.setOnAction(e -> showSupplierStatistics());
		countGreaterBtn.setOnAction(e -> showSuppliersCountGreater());
		branchBtn.setOnAction(e -> showSuppliersBybranch());
		productBranchBtn.setOnAction(e -> showProductbranchSupplier());

		HBox inputsBox = new HBox(10);
		inputsBox.setAlignment(Pos.CENTER_LEFT);
		inputsBox.getChildren().addAll(new Label("Supplier:"), supplierCombo, new Label("Product:"), productCombo,
				new Label("Branch:"), branchCombo, new Label("Count >"), countField);

		HBox buttonsBox = new HBox(10);
		buttonsBox.setAlignment(Pos.CENTER_LEFT);
		buttonsBox.getChildren().addAll(supplierProductsBtn, productSuppliersBtn, statisticsBtn, countGreaterBtn,
				branchBtn, productBranchBtn);

		table = new TableView<>();
		table.setPrefHeight(450);
		table.setStyle("-fx-background-color:white;");

		root.getChildren().addAll(title, inputsBox, buttonsBox, table);
		showSupplierStatistics();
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

	private void loadSuppliers() {

		ObservableList<String> suppliers = FXCollections.observableArrayList();

		String sql = "SELECT Supplier_ID, Supplier_Name FROM Supplier";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				suppliers.add(rs.getInt("Supplier_ID") + " - " + rs.getString("Supplier_Name"));
			}

			supplierCombo.setItems(suppliers);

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

	private void showSupplierProducts() {

		int supplierId = getSelectedId(supplierCombo, "Please select a supplier.");

		if (supplierId == -1)
			return;

		String sql = """
				SELECT p.Product_Name,
				       c.Category_Name
				FROM Supplier s
				JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
				JOIN Product p ON sp.Product_ID = p.Product_ID
				JOIN Category c ON p.Category_ID = c.Category_ID
				WHERE s.Supplier_ID = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, supplierId);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showProductSuppliers() {

		String productName = getSelectedName(productCombo, "Please select a product.");

		if (productName == null)
			return;

		String sql = """
				SELECT DISTINCT s.Supplier_Name
				FROM Supplier s
				JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
				JOIN Product p ON sp.Product_ID = p.Product_ID
				WHERE p.Product_Name = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, productName);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showSupplierStatistics() {

		String sql = """
				SELECT s.Supplier_Name,
				       COUNT(DISTINCT sp.Product_ID) AS Total_Medicines
				FROM Supplier s
				JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
				GROUP BY s.Supplier_Name
				""";

		executeQuery(sql);
	}

	private void showSuppliersCountGreater() {

		String text = countField.getText().trim();

		if (text.isEmpty()) {
			showAlert("Please enter count value.");
			return;
		}

		int count;

		try {
			count = Integer.parseInt(text);
		} catch (NumberFormatException e) {
			showAlert("Count must be a number.");
			return;
		}

		String sql = """
				SELECT s.Supplier_Name,
				       COUNT(DISTINCT sp.Product_ID) AS Total_Medicines
				FROM Supplier s
				JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
				GROUP BY s.Supplier_Name
				HAVING COUNT(DISTINCT sp.Product_ID) > ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, count);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showSuppliersBybranch() {

		int branchId = getSelectedId(branchCombo, "Please select a branch.");

		if (branchId == -1)
			return;

		String sql = """
				SELECT DISTINCT s.Supplier_Name,
				                b.branch_Name
				FROM Supplier s
				JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
				JOIN Product p ON sp.Product_ID = p.Product_ID
				JOIN DistributionDetails dd ON p.Product_ID = dd.Product_ID
				JOIN Distribution d ON dd.Distribution_ID = d.Distribution_ID
				 JOIN branch b ON d.branch_ID = b.branch_ID
				WHERE d.branch_ID = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, branchId);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showProductbranchSupplier() {

		String productName = getSelectedName(productCombo, "Please select a product.");

		if (productName == null)
			return;

		int branchId = getSelectedId(branchCombo, "Please select a branch.");

		if (branchId == -1)
			return;

		String sql = """
				SELECT DISTINCT s.Supplier_Name,
				                p.Product_Name,
				                b.branch_Name
				FROM Supplier s
				JOIN Supply sp ON s.Supplier_ID = sp.Supplier_ID
				JOIN Product p ON sp.Product_ID = p.Product_ID
				JOIN DistributionDetails dd ON p.Product_ID = dd.Product_ID
				JOIN Distribution d ON dd.Distribution_ID = d.Distribution_ID
				 JOIN branch b ON d.branch_ID = b.branch_ID
				WHERE p.Product_Name = ?
				AND d.branch_ID = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, productName);
			ps.setInt(2, branchId);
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