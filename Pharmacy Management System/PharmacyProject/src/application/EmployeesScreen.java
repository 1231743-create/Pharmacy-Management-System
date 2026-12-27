package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.*;

public class EmployeesScreen {

	private VBox root;
	private TableView<ObservableList<String>> table;

	private ComboBox<String> branchCombo;
	private ComboBox<String> positionCombo;
	private TextField salaryField;

	private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

	public EmployeesScreen() {
		createView();
	}

	private void createView() {

		root = new VBox(15);
		root.setPadding(new Insets(20));
		root.setStyle("-fx-background-color:#F7F3EC;");

		Label title = new Label("employee Management");
		title.setStyle("-fx-font-size:24px; -fx-font-weight:bold; -fx-text-fill:#2E7D32;");

		branchCombo = new ComboBox<>();
		branchCombo.setPromptText("Select branch");
		branchCombo.setPrefWidth(160);
		loadbranches();

		positionCombo = new ComboBox<>();
		positionCombo.setPromptText("Select Position");
		positionCombo.setPrefWidth(160);
		positionCombo.setItems(FXCollections.observableArrayList("Manager", "Pharmacist", "Cashier", "Assistant"));

		salaryField = new TextField();
		salaryField.setPromptText("Salary Amount");
		salaryField.setPrefWidth(150);

		Button searchByBranchBtn = createButton("By branch");
		searchByBranchBtn.setPrefWidth(150);
		
		Button managersBtn = createButton("Managers");
		managersBtn.setPrefWidth(150);

		Button salaryBtn = createButton("Salary >");
		salaryBtn.setPrefWidth(150);

		Button positionBtn = createButton("By Position");
		positionBtn.setPrefWidth(150);

		Button showAllBtn = createButton("Show All");
		showAllBtn.setPrefWidth(150);

		Button avgSalaryBtn = createButton("Avg Salary");
		avgSalaryBtn.setPrefWidth(150);


		searchByBranchBtn.setOnAction(e -> showemployeesBybranch());
		managersBtn.setOnAction(e -> showManagers());
		salaryBtn.setOnAction(e -> showemployeesSalaryGreater());
		positionBtn.setOnAction(e -> showemployeesByPosition());
		showAllBtn.setOnAction(e -> showAllemployees());
		avgSalaryBtn.setOnAction(e -> showAverageSalary());
		HBox inputsBox = new HBox(10);
		inputsBox.setAlignment(Pos.CENTER_LEFT);
		inputsBox.getChildren().addAll(new Label("Branch:"), branchCombo, new Label("Position:"), positionCombo,
				new Label("Salary >"), salaryField);

		HBox buttonsBox = new HBox(10);
		buttonsBox.setAlignment(Pos.CENTER_LEFT);
		buttonsBox.getChildren().addAll(searchByBranchBtn, managersBtn, salaryBtn, positionBtn, showAllBtn,
				avgSalaryBtn);

		table = new TableView<>();
		table.setPrefHeight(450);
		table.setStyle("-fx-background-color:white;");

		root.getChildren().addAll(title, inputsBox, buttonsBox, table);
		showAllemployees();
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

	private void showemployeesBybranch() {

		int branchId = getSelectedbranchId();

		if (branchId == -1)
			return;

		String sql = """
				SELECT e.employee_ID,
				       e.Name,
				       e.Position,
				       e.Salary,
				       b.branch_Name
				FROM employee e
				 JOIN branch b ON e.branch_ID = b.branch_ID
				WHERE e.branch_ID = ?
				ORDER BY e.Name
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, branchId);

			ResultSet rs = ps.executeQuery();
			fillTable(rs);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showManagers() {

		String sql = """
				SELECT b.branch_ID,
				       b.branch_Name,
				       e.Name AS Manager_Name
				FROM employee e
				 JOIN branch b ON e.branch_ID = b.branch_ID
				WHERE e.Position = 'Manager'
				ORDER BY b.branch_ID
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ResultSet rs = ps.executeQuery();
			fillTable(rs);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showemployeesSalaryGreater() {

		String salaryText = salaryField.getText().trim();

		if (salaryText.isEmpty()) {
			showAlert("Please enter salary amount.");
			return;
		}

		double salary;

		try {
			salary = Double.parseDouble(salaryText);
		} catch (NumberFormatException e) {
			showAlert("Salary must be a number.");
			return;
		}

		String sql = """
				SELECT e.employee_ID,
				       e.Name,
				       e.Position,
				       e.Salary,
				       b.branch_Name
				FROM employee e
				 JOIN branch b ON e.branch_ID = b.branch_ID
				WHERE e.Salary > ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDouble(1, salary);

			ResultSet rs = ps.executeQuery();
			fillTable(rs);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showemployeesByPosition() {

		String position = positionCombo.getValue();

		if (position == null) {
			showAlert("Please select a position.");
			return;
		}

		String sql = """
				SELECT e.employee_ID,
				       e.Name,
				       e.Position,
				       e.Salary,
				       b.branch_Name
				FROM employee e
				 JOIN branch b ON e.branch_ID = b.branch_ID
				WHERE e.Position = ?
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, position);

			ResultSet rs = ps.executeQuery();
			fillTable(rs);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showAllemployees() {

		String sql = """
				SELECT e.employee_ID,
				       e.Name,
				       e.Position,
				       e.Salary,
				       b.branch_Name
				FROM employee e
				 JOIN branch b ON e.branch_ID = b.branch_ID
				ORDER BY e.Name
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ResultSet rs = ps.executeQuery();
			fillTable(rs);

		} catch (SQLException e) {
			showAlert(e.getMessage());
		}
	}

	private void showAverageSalary() {

		String sql = """
				SELECT b.branch_ID,
				       b.branch_Name,
				       AVG(e.Salary) AS Average_Salary
				FROM employee e
				 JOIN branch b ON e.branch_ID = b.branch_ID
				GROUP BY b.branch_ID, b.branch_Name
				""";

		try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {

			ResultSet rs = ps.executeQuery();
			fillTable(rs);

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