package application;

public class Inventory {

	private int inventoryID;
	private int warehouseID;
	private int productID;
	private int quantity;

	public Inventory(int inventoryID, int warehouseID, int productID, int quantity) {

		setInventoryID(inventoryID);
		setWarehouseID(warehouseID);
		setProductID(productID);
		setQuantity(quantity);
	}

	public int getInventoryID() {
		return inventoryID;
	}

	public int getWarehouseID() {
		return warehouseID;
	}

	public int getProductID() {
		return productID;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setInventoryID(int inventoryID) {
		if (inventoryID <= 0)
			throw new IllegalArgumentException("Inventory ID must be positive");
		this.inventoryID = inventoryID;
	}

	public void setWarehouseID(int warehouseID) {
		if (warehouseID <= 0)
			throw new IllegalArgumentException("Warehouse ID must be positive");
		this.warehouseID = warehouseID;
	}

	public void setProductID(int productID) {
		if (productID <= 0)
			throw new IllegalArgumentException("Product ID must be positive");
		this.productID = productID;
	}

	public void setQuantity(int quantity) {
		if (quantity < 0)
			throw new IllegalArgumentException("Quantity cannot be negative");
		this.quantity = quantity;
	}
}
