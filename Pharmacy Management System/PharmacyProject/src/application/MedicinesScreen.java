package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class MedicinesScreen {

	private VBox root;
	private TableView<ObservableList<String>> table;

	private ComboBox<String> categoryCombo;
	private TextField minPriceField;
	private TextField maxPriceField;
	private DatePicker expiryPicker;

	private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

	public MedicinesScreen() {
		createView();
	}

	private void createView() {

		root = new VBox(15);
		root.setPadding(new Insets(20));
		root.setStyle("-fx-background-color:#F7F3EC;");

		Label title = new Label("Medicine Management");
		title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

		categoryCombo = new ComboBox<>();
		categoryCombo.setPromptText("Select Category");
		categoryCombo.setPrefWidth(160);
		loadCategories();

		minPriceField = new TextField();
		minPriceField.setPromptText("Min Price");
		minPriceField.setPrefWidth(100);

		maxPriceField = new TextField();
		maxPriceField.setPromptText("Max Price");
		maxPriceField.setPrefWidth(100);

		expiryPicker = new DatePicker();
		expiryPicker.setPromptText("Expiry Before");

		Button categoryBtn = createButton("By Category");
		categoryBtn.setPrefWidth(165);

		Button priceRangeBtn = createButton("Price Range");
		priceRangeBtn.setPrefWidth(165);

		Button sortPriceBtn = createButton("Sort Price");
		sortPriceBtn.setPrefWidth(165);

		Button expiryBtn = createButton("Expiry Check");
		expiryBtn.setPrefWidth(165);

		Button avgBtn = createButton("Above Avg Price");
		avgBtn.setPrefWidth(165);

		Button unsoldBtn = createButton("Unsold");
		unsoldBtn.setPrefWidth(165);

		Button statsBtn = createButton("Category Stats");
		statsBtn.setPrefWidth(165);

		Button showAllBtn = createButton("Show All");
		showAllBtn.setPrefWidth(165);

		categoryBtn.setOnAction(e -> searchByCategory());
		priceRangeBtn.setOnAction(e -> searchByPriceRange());
		sortPriceBtn.setOnAction(e -> sortByPrice());
		expiryBtn.setOnAction(e -> showExpiryBefore());
		avgBtn.setOnAction(e -> showAboveAveragePrice());
		unsoldBtn.setOnAction(e -> showUnsoldProducts());
		statsBtn.setOnAction(e -> showCategoryStatistics());
		showAllBtn.setOnAction(e -> showAllMedicines());
		HBox inputsBox = new HBox(10);
		inputsBox.setAlignment(Pos.CENTER_LEFT);
		inputsBox.getChildren().addAll(new Label("Category:"), categoryCombo, new Label("Price:"), minPriceField,
				maxPriceField, new Label("Expiry:"), expiryPicker);

		HBox buttonsBox1 = new HBox(10);
		buttonsBox1.setAlignment(Pos.CENTER);
		buttonsBox1.getChildren().addAll(categoryBtn, priceRangeBtn, sortPriceBtn, expiryBtn);
		HBox buttonsBox2 = new HBox(10);
		buttonsBox2.setAlignment(Pos.CENTER);
		buttonsBox2.getChildren().addAll(avgBtn, unsoldBtn, statsBtn, showAllBtn);
		table = new TableView<>();
		table.setPrefHeight(450);
		table.setStyle("-fx-background-color:white;");

		root.getChildren().addAll(title, inputsBox, buttonsBox1, buttonsBox2, table);
		showAllMedicines();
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

	private void loadCategories() {

		ObservableList<String> categories = FXCollections.observableArrayList();

		String sql = "SELECT Category_Name FROM Category";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				categories.add(rs.getString("Category_Name"));
			}

			categoryCombo.setItems(categories);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showAllMedicines() {

		String sql = """
				SELECT p.Product_ID,
				       p.Product_Name,
				       c.Category_Name,
				       p.Price
				FROM Product p
				JOIN Category c ON p.Category_ID = c.Category_ID
				ORDER BY c.Category_Name
				""";

		executeQuery(sql);
	}

	private void searchByCategory() {

		String category = categoryCombo.getValue();

		if (category == null) {
			showAlert("Please select a category.");
			return;
		}

		String sql = """
				SELECT p.Product_ID,
				       p.Product_Name,
				       c.Category_Name,
				       p.Price
				FROM Product p
				JOIN Category c ON p.Category_ID = c.Category_ID
				WHERE c.Category_Name = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, category);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void searchByPriceRange() {

		String minText = minPriceField.getText().trim();
		String maxText = maxPriceField.getText().trim();

		if (minText.isEmpty() || maxText.isEmpty()) {
			showAlert("Please enter min and max price.");
			return;
		}

		double min, max;

		try {
			min = Double.parseDouble(minText);
			max = Double.parseDouble(maxText);
		} catch (NumberFormatException e) {
			showAlert("Price must be a number.");
			return;
		}

		String sql = """
				SELECT Product_ID,
				       Product_Name,
				       Price
				FROM Product
				WHERE Price BETWEEN ? AND ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDouble(1, min);
			ps.setDouble(2, max);
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void sortByPrice() {

		String sql = """
				SELECT Product_ID,
				       Product_Name,
				       Price
				FROM Product
				ORDER BY Price
				""";

		executeQuery(sql);
	}

	private void showExpiryBefore() {

		if (expiryPicker.getValue() == null) {
			showAlert("Please select expiry date.");
			return;
		}

		String sql = """
				SELECT p.Product_Name,
				       b.Expiry_Date
				FROM Product p
				JOIN Batch b ON p.Product_ID = b.Product_ID
				WHERE b.Expiry_Date < ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDate(1, Date.valueOf(expiryPicker.getValue()));
			fillTable(ps.executeQuery());

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showAboveAveragePrice() {

		String sql = """
				SELECT Product_Name,
				       Price
				FROM Product
				WHERE Price >
				(
				    SELECT AVG(Price)
				    FROM Product
				)
				""";

		executeQuery(sql);
	}

	private void showUnsoldProducts() {

		String sql = """
				SELECT p.Product_ID,
				       p.Product_Name
				FROM Product p
				WHERE NOT EXISTS
				(
				    SELECT sd.Sale_ID
				    FROM SaleDetails sd
				    WHERE sd.Product_ID = p.Product_ID
				)
				""";

		executeQuery(sql);
	}

	private void showCategoryStatistics() {

		String sql = """
				SELECT c.Category_Name,
				       COUNT(p.Product_ID) AS Total_Medicines
				FROM Category c
				JOIN Product p ON c.Category_ID = p.Category_ID
				GROUP BY c.Category_Name
				""";

		executeQuery(sql);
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