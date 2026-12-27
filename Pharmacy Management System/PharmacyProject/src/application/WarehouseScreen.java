package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class WarehouseScreen {

	private VBox root;
	private TableView<ObservableList<String>> table;

	private TextField quantityField;
	private TextField lowStockField;

	private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

	public WarehouseScreen() {
		createView();
	}

	private void createView() {

		root = new VBox(15);
		root.setPadding(new Insets(20));
		root.setStyle("-fx-background-color:#F7F3EC;");

		Label title = new Label("Warehouse Management");
		title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

		quantityField = new TextField();
		quantityField.setPromptText("Quantity >");
		quantityField.setPrefWidth(120);

		lowStockField = new TextField();
		lowStockField.setPromptText("Low Stock <");
		lowStockField.setPrefWidth(120);

		Button inventoryBtn = createButton("Show Inventory");
		inventoryBtn.setPrefWidth(160);
		Button quantityBtn = createButton("Quantity >");
		quantityBtn.setPrefWidth(160);
		Button totalBtn = createButton("Total Quantity");
		totalBtn.setPrefWidth(160);
		Button lowStockBtn = createButton("Low Stock");
		lowStockBtn.setPrefWidth(160);

		inventoryBtn.setOnAction(e -> showInventory());
		quantityBtn.setOnAction(e -> showQuantityGreater());
		totalBtn.setOnAction(e -> showTotalQuantity());
		lowStockBtn.setOnAction(e -> showLowStock());

		HBox inputsBox = new HBox(10);
		inputsBox.setAlignment(Pos.CENTER_LEFT);
		inputsBox.getChildren().addAll(new Label("Quantity >"), quantityField, new Label("Low Stock <"), lowStockField);

		HBox buttonsBox = new HBox(10);
		buttonsBox.setAlignment(Pos.CENTER_LEFT);
		buttonsBox.getChildren().addAll(inventoryBtn, quantityBtn, totalBtn, lowStockBtn);

		table = new TableView<>();
		table.setPrefHeight(450);
		table.setStyle("-fx-background-color:white;");

		root.getChildren().addAll(title, inputsBox, buttonsBox, table);
		showInventory();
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

	private void showInventory() {

		String sql = """
				SELECT p.Product_Name,
				       c.Category_Name,
				       SUM(i.Quantity) AS Total_Quantity
				FROM Product p
				JOIN Category c ON p.Category_ID = c.Category_ID
				JOIN Inventory i ON p.Product_ID = i.Product_ID
				GROUP BY p.Product_ID, p.Product_Name, c.Category_Name
				""";

		executeQuery(sql);
	}

	private void showQuantityGreater() {

		String text = quantityField.getText().trim();

		if (text.isEmpty()) {
			showAlert("Please enter quantity value.");
			return;
		}

		int quantity;

		try {
			quantity = Integer.parseInt(text);
		} catch (NumberFormatException e) {
			showAlert("Quantity must be a number.");
			return;
		}

		String sql = """
				SELECT p.Product_Name,
				       i.Quantity
				FROM Product p
				JOIN Inventory i ON p.Product_ID = i.Product_ID
				WHERE i.Quantity > ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, quantity);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showTotalQuantity() {

		String sql = """
				SELECT SUM(Quantity) AS Total_Quantity
				FROM Inventory
				""";

		executeQuery(sql);
	}

	private void showLowStock() {

		String text = lowStockField.getText().trim();

		if (text.isEmpty()) {
			showAlert("Please enter low stock value.");
			return;
		}

		int quantity;

		try {
			quantity = Integer.parseInt(text);
		} catch (NumberFormatException e) {
			showAlert("Low stock must be a number.");
			return;
		}

		String sql = """
				SELECT p.Product_Name,
				       i.Quantity
				FROM Product p
				JOIN Inventory i ON p.Product_ID = i.Product_ID
				WHERE i.Quantity < ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, quantity);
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