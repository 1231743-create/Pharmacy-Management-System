package application;

import java.time.LocalDate;

public class Distribution {

	private int distributionID;
	private int branchID;
	private int warehouseID;
	private LocalDate distributionDate;

	public Distribution(int distributionID, int branchID, int warehouseID, LocalDate distributionDate) {

		setDistributionID(distributionID);
		setBranchID(branchID);
		setWarehouseID(warehouseID);
		setDistributionDate(distributionDate);
	}

	public int getDistributionID() {
		return distributionID;
	}

	public int getBranchID() {
		return branchID;
	}

	public int getWarehouseID() {
		return warehouseID;
	}

	public LocalDate getDistributionDate() {
		return distributionDate;
	}

	public void setDistributionID(int distributionID) {
		if (distributionID <= 0)
			throw new IllegalArgumentException("Distribution ID must be positive");
		this.distributionID = distributionID;
	}

	public void setBranchID(int branchID) {
		if (branchID <= 0)
			throw new IllegalArgumentException("Branch ID must be positive");
		this.branchID = branchID;
	}

	public void setWarehouseID(int warehouseID) {
		if (warehouseID <= 0)
			throw new IllegalArgumentException("Warehouse ID must be positive");
		this.warehouseID = warehouseID;
	}

	public void setDistributionDate(LocalDate distributionDate) {
		if (distributionDate == null)
			throw new IllegalArgumentException("Date is required");
		this.distributionDate = distributionDate;
	}
}
