package application;

import java.time.LocalDate;

public class Batch {

	private int batchID;
	private int productID;
	private String batchNumber;
	private LocalDate productionDate;
	private LocalDate expiryDate;
	private int quantity;

	public Batch(int batchID, int productID, String batchNumber, LocalDate productionDate, LocalDate expiryDate,
			int quantity) {

		setBatchID(batchID);
		setProductID(productID);
		setBatchNumber(batchNumber);
		setProductionDate(productionDate);
		setExpiryDate(expiryDate);
		setQuantity(quantity);
	}

	public int getBatchID() {
		return batchID;
	}

	public void setBatchID(int batchID) {
		if (batchID <= 0)
			throw new IllegalArgumentException("Batch ID must be positive");
		this.batchID = batchID;
	}

	public int getProductID() {
		return productID;
	}

	public void setProductID(int productID) {
		if (productID <= 0)
			throw new IllegalArgumentException("Product ID must be positive");
		this.productID = productID;
	}

	public String getBatchNumber() {
		return batchNumber;
	}

	public void setBatchNumber(String batchNumber) {
		if (batchNumber == null || batchNumber.trim().isEmpty())
			throw new IllegalArgumentException("Batch number is required");
		this.batchNumber = batchNumber;
	}

	public LocalDate getProductionDate() {
		return productionDate;
	}

	public void setProductionDate(LocalDate productionDate) {
		if (productionDate == null)
			throw new IllegalArgumentException("Production date is required");
		this.productionDate = productionDate;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		if (expiryDate == null)
			throw new IllegalArgumentException("Expiry date is required");
		if (productionDate != null && expiryDate.isBefore(productionDate))
			throw new IllegalArgumentException("Expiry date must be after production date");
		this.expiryDate = expiryDate;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		if (quantity < 0)
			throw new IllegalArgumentException("Quantity cannot be negative");
		this.quantity = quantity;
	}
}
