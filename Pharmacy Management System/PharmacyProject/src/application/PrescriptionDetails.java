package application;

public class PrescriptionDetails {

	private int prescriptionID;
	private int productID;
	private int quantity;
	private String dosage;

	public PrescriptionDetails(int prescriptionID, int productID, int quantity, String dosage) {

		setPrescriptionID(prescriptionID);
		setProductID(productID);
		setQuantity(quantity);
		setDosage(dosage);
	}

	public int getPrescriptionID() {
		return prescriptionID;
	}

	public void setPrescriptionID(int prescriptionID) {
		if (prescriptionID <= 0)
			throw new IllegalArgumentException("Prescription ID must be positive");
		this.prescriptionID = prescriptionID;
	}

	public int getProductID() {
		return productID;
	}

	public void setProductID(int productID) {
		if (productID <= 0)
			throw new IllegalArgumentException("Product ID must be positive");
		this.productID = productID;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		if (quantity <= 0)
			throw new IllegalArgumentException("Quantity must be greater than zero");
		this.quantity = quantity;
	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		if (dosage == null || dosage.trim().isEmpty())
			throw new IllegalArgumentException("Dosage is required");
		this.dosage = dosage;
	}
}
