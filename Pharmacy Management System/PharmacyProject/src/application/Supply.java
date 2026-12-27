package application;

import java.time.LocalDate;

public class Supply {
	private int supplierID;
	private int productID;
	private double unitPrice;
	private LocalDate supplyDate;

	public Supply(int supplierID, int productID, double unitPrice, LocalDate supplyDate) {
		setSupplierID(supplierID);
		setProductID(productID);
		setUnitPrice(unitPrice);
		setSupplyDate(supplyDate);
	}


	public int getSupplierID() {
		return supplierID;
	}

	public void setSupplierID(int supplierID) {
		if (supplierID <= 0)
			throw new IllegalArgumentException("Supplier ID must be positive");
		this.supplierID = supplierID;
	}

	public int getProductID() {
		return productID;
	}

	public void setProductID(int productID) {
		if (productID <= 0)
			throw new IllegalArgumentException("Product ID must be positive");
		this.productID = productID;
	}

	public double getUnitPrice() {
		return unitPrice;
	}


	public void setUnitPrice(double unitPrice) {
		if (unitPrice < 0.0)
			throw new IllegalArgumentException("Cannot be negative");
		this.unitPrice = unitPrice;
	}


	public LocalDate getSupplyDate() {
		return supplyDate;
	}

	public void setSupplyDate(LocalDate supplyDate) {
		if (supplyDate == null)
			throw new IllegalArgumentException("Supply date is required");
		this.supplyDate = supplyDate;
	}
}
