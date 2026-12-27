package application;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.*;

public class PharmacyGUI extends Application {

	private BorderPane root;

	private final String URL = "jdbc:mysql://localhost:3306/PharmacyProject";
	private final String USER = "root";
	private final String PASSWORD = "1231743";

	@Override
	public void start(Stage stage) {

		root = new BorderPane();
		root.setStyle("-fx-background-color:#F7F3EC;");

		root.setTop(createTopBar());
		root.setLeft(createSideBar());
		root.setCenter(createDashboard());

		Scene scene = new Scene(root, 1200, 700);

		stage.setTitle("Osama Pharmacy System");
		stage.setScene(scene);
		stage.show();
	}

	private Connection connect() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

	private HBox createTopBar() {

		Label title = new Label("Osama Pharmacy System");
		title.setStyle("-fx-font-size:28px; -fx-font-weight:bold; -fx-text-fill:#0B5D1E;");

		Label admin = new Label("Welcome, Admin");
		admin.setStyle("-fx-font-size:16px; -fx-font-weight:bold; -fx-text-fill:#0B5D1E;");

		Region space = new Region();
		HBox.setHgrow(space, Priority.ALWAYS);

		HBox top = new HBox(20, title, space, admin);
		top.setPadding(new Insets(20));
		top.setAlignment(Pos.CENTER_LEFT);
		top.setStyle("-fx-background-color:#F7F3EC;");

		return top;
	}

	private VBox createSideBar() {

		VBox side = new VBox(12);
		side.setPadding(new Insets(20));
		side.setPrefWidth(220);
		side.setStyle("-fx-background-color:#0B4F3A;");

		ImageView logo = new ImageView();

		try {
			logo.setImage(new Image(getClass().getResourceAsStream("/image.png")));
			logo.setFitWidth(150);
			logo.setFitHeight(150);
			logo.setPreserveRatio(true);
		} catch (Exception e) {
			System.out.println("Logo not found");
		}

		HBox logoBox = new HBox(logo);
		logoBox.setAlignment(Pos.CENTER);

		Button dashboardBtn = sideButton("🏠 Dashboard");
		Button branchesBtn = sideButton("🏢 Branches");
		Button employeesBtn = sideButton("👨‍💼 Employees");
		Button medicinesBtn = sideButton("💊 Medicines");
		Button warehouseBtn = sideButton("📦 Warehouse");
		Button suppliersBtn = sideButton("🚚 Suppliers");
		Button distributionBtn = sideButton("🔄 Distribution");
		Button salesBtn = sideButton("💰 Sales");
		Button dataManagementBtn = sideButton("🛠 Data Management");
		Button reportsBtn = sideButton("📊 Reports");
		Button exitBtn = sideButton("🚪 Exit");

		dashboardBtn.setOnAction(e -> root.setCenter(createDashboard()));
		branchesBtn.setOnAction(e -> root.setCenter(new BranchesScreen().getView()));
		employeesBtn.setOnAction(e -> root.setCenter(new EmployeesScreen().getView()));
		medicinesBtn.setOnAction(e -> root.setCenter(new MedicinesScreen().getView()));
		warehouseBtn.setOnAction(e -> root.setCenter(new WarehouseScreen().getView()));
		suppliersBtn.setOnAction(e -> root.setCenter(new SuppliersScreen().getView()));
		distributionBtn.setOnAction(e -> root.setCenter(new DistributionScreen().getView()));
		salesBtn.setOnAction(e -> root.setCenter(new SalesScreen().getView()));
		dataManagementBtn.setOnAction(e -> root.setCenter(new DataManagementScreen().getView()));
		reportsBtn.setOnAction(e -> root.setCenter(new ReportsScreen().getView()));
		exitBtn.setOnAction(e -> System.exit(0));

		logo.setImage(new Image(getClass().getResourceAsStream("/image.png")));
		logo.setFitWidth(150);
		logo.setFitHeight(150);
		logo.setPreserveRatio(true);

		side.getChildren().addAll(logoBox, dashboardBtn, branchesBtn, employeesBtn, medicinesBtn, warehouseBtn,
				suppliersBtn, distributionBtn, salesBtn, dataManagementBtn, reportsBtn, exitBtn);

		return side;
	}

	private Button sideButton(String text) {

		Button btn = new Button(text);
		btn.setPrefWidth(180);
		btn.setPrefHeight(42);

		btn.setStyle("-fx-background-color:transparent;" + "-fx-text-fill:white;" + "-fx-font-size:15px;"
				+ "-fx-font-weight:bold;" + "-fx-alignment:center-left;");

		return btn;
	}

	private ScrollPane createDashboard() {

		VBox dashboard = new VBox(20);
		dashboard.setPadding(new Insets(20));
		dashboard.setStyle("-fx-background-color:#F7F3EC;");

		HBox cards = new HBox(15);
		cards.getChildren().addAll(card("Total Sales", getTotalSales() + " ₪"), card("Total Orders", getCount("sales")),
				card("Total Products", getCount("product")), card("Total Customers", getCount("customer")),
				card("Low Stock", getLowStockCount()));

		HBox row1 = new HBox(20);
		row1.getChildren().addAll(createLineChart(), createPieChart());

		HBox row2 = new HBox(20);
		row2.getChildren().addAll(createTopProductsChart(), createBranchSalesChart());

		dashboard.getChildren().addAll(cards, row1, row2);

		ScrollPane scroll = new ScrollPane(dashboard);
		scroll.setFitToWidth(true);
		scroll.setStyle("-fx-background:#F7F3EC; -fx-background-color:#F7F3EC;");

		return scroll;
	}

	private VBox card(String title, String value) {

		Label t = new Label(title);
		Label v = new Label(value);

		t.setStyle("-fx-font-size:14px;");
		v.setStyle("-fx-font-size:26px; -fx-font-weight:bold; -fx-text-fill:#0B5D1E;");

		VBox box = new VBox(8, t, v);
		box.setAlignment(Pos.CENTER);
		box.setPrefSize(170, 90);
		box.setStyle("-fx-background-color:white;" + "-fx-border-color:#D8C7A8;" + "-fx-background-radius:10;"
				+ "-fx-border-radius:10;");

		return box;
	}

	private String getCount(String tableName) {

		String sql = "SELECT COUNT(*) FROM " + tableName;

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next())
				return rs.getString(1);

		} catch (SQLException e) {
			return "0";
		}

		return "0";
	}

	private String getTotalSales() {

		String sql = "SELECT IFNULL(SUM(Total_Amount), 0) FROM sales";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next())
				return rs.getString(1);

		} catch (SQLException e) {
			return "0";
		}

		return "0";
	}

	private String getLowStockCount() {

		String sql = """
				SELECT COUNT(*)
				FROM (
				    SELECT Product_ID, SUM(Quantity) AS Total_Quantity
				    FROM inventory
				    GROUP BY Product_ID
				    HAVING SUM(Quantity) < 20
				) x
				""";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next())
				return rs.getString(1);

		} catch (SQLException e) {
			return "0";
		}

		return "0";
	}

	private LineChart<String, Number> createLineChart() {

		CategoryAxis x = new CategoryAxis();
		NumberAxis y = new NumberAxis();

		LineChart<String, Number> chart = new LineChart<>(x, y);
		chart.setTitle("Sales Overview");
		chart.setPrefSize(520, 300);

		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Sales");

		String sql = """
				SELECT Sale_Date, SUM(Total_Amount) AS Total_Sales
				FROM sales
				GROUP BY Sale_Date
				ORDER BY Sale_Date
				""";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				series.getData().add(new XYChart.Data<>(rs.getString("Sale_Date"), rs.getDouble("Total_Sales")));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		chart.getData().add(series);

		Platform.runLater(() -> {
			if (series.getNode() != null && series.getNode().lookup(".chart-series-line") != null) {
				series.getNode().lookup(".chart-series-line").setStyle("-fx-stroke:#0B5D1E; -fx-stroke-width:3px;");
			}

			for (XYChart.Data<String, Number> data : series.getData()) {
				if (data.getNode() != null) {
					data.getNode().setStyle("-fx-background-color:#0B5D1E, white;");
				}
			}
		});

		return chart;
	}

	private PieChart createPieChart() {

		PieChart chart = new PieChart();
		chart.setTitle("Products by Category");
		chart.setPrefSize(520, 300);
		chart.setLegendVisible(false);

		String sql = """
				SELECT c.Category_Name,
				       COUNT(p.Product_ID) AS Total
				FROM category c
				LEFT JOIN product p ON c.Category_ID = p.Category_ID
				GROUP BY c.Category_Name
				""";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				chart.getData().add(new PieChart.Data(rs.getString("Category_Name"), rs.getInt("Total")));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		Platform.runLater(() -> {
			String[] colors = { "#0B5D1E", "#2E7D32", "#4CAF50", "#81C784", "#A5D6A7", "#C8E6C9" };

			for (int i = 0; i < chart.getData().size(); i++) {
				if (chart.getData().get(i).getNode() != null) {
					chart.getData().get(i).getNode().setStyle("-fx-pie-color:" + colors[i % colors.length] + ";");
				}
			}
		});

		return chart;
	}

	private BarChart<String, Number> createTopProductsChart() {

		CategoryAxis x = new CategoryAxis();
		NumberAxis y = new NumberAxis();

		BarChart<String, Number> chart = new BarChart<>(x, y);
		chart.setTitle("Top 5 Best Selling Products");
		chart.setPrefSize(520, 300);

		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Quantity Sold");

		String sql = """
				SELECT p.Product_Name,
				       SUM(sd.Quantity) AS Total_Sold
				FROM product p
				JOIN saledetails sd ON p.Product_ID = sd.Product_ID
				GROUP BY p.Product_Name
				ORDER BY Total_Sold DESC
				LIMIT 5
				""";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				series.getData().add(new XYChart.Data<>(rs.getString("Product_Name"), rs.getInt("Total_Sold")));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		chart.getData().add(series);
		makeBarsGreen(series);

		return chart;
	}

	private BarChart<String, Number> createBranchSalesChart() {

		CategoryAxis x = new CategoryAxis();
		NumberAxis y = new NumberAxis();

		BarChart<String, Number> chart = new BarChart<>(x, y);
		chart.setTitle("Sales by Branch");
		chart.setPrefSize(520, 300);

		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Sales");

		String sql = """
				SELECT b.Branch_Name,
				       IFNULL(SUM(s.Total_Amount), 0) AS Total_Sales
				FROM branch b
				LEFT JOIN sales s ON b.Branch_ID = s.Branch_ID
				GROUP BY b.Branch_Name
				""";

		try (Connection con = connect();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				series.getData().add(new XYChart.Data<>(rs.getString("Branch_Name"), rs.getDouble("Total_Sales")));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		chart.getData().add(series);
		makeBarsGreen(series);

		return chart;
	}

	private void makeBarsGreen(XYChart.Series<String, Number> series) {

		Platform.runLater(() -> {
			for (XYChart.Data<String, Number> data : series.getData()) {
				if (data.getNode() != null) {
					data.getNode().setStyle("-fx-bar-fill:#0B5D1E;");
				}
			}

			if (series.getNode() != null && series.getNode().lookup(".chart-legend-item-symbol") != null) {

				series.getNode().lookup(".chart-legend-item-symbol").setStyle("-fx-background-color:#0B5D1E;");
			}
		});
	}

	public static void main(String[] args) {
		launch(args);
	}
}