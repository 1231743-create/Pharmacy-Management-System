package application;

public class Warehouse {
	private int warehouseID;
	private String warehouseName;
	private String location;

	public Warehouse(int warehouseID, String warehouseName, String location) {

		setWarehouseID(warehouseID);
		setWarehouseName(warehouseName);
		setLocation(location);
	}

	public int getWarehouseID() {
		return warehouseID;
	}

	public void setWarehouseID(int warehouseID) {
		if (warehouseID <= 0) {
			throw new IllegalArgumentException("Warehouse ID must be positive");
		}
		this.warehouseID = warehouseID;
	}

	public String getWarehouseName() {
		return warehouseName;
	}

	public void setWarehouseName(String warehouseName) {
		if (warehouseName == null || warehouseName.trim().isEmpty()) {
			throw new IllegalArgumentException("Warehouse name is required");
		}
		this.warehouseName = warehouseName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		if (location == null || location.trim().isEmpty()) {
			throw new IllegalArgumentException("Location is required");
		}
		this.location = location;
	}

	@Override
	public String toString() {
		return warehouseName;
	}
}
