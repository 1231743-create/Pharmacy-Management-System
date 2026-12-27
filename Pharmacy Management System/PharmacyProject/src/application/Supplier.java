package application;

public class Supplier {

	private int supplierID;
	private String supplierName;
	private String phone;

	public Supplier(int supplierID, String supplierName, String phone) {
		setSupplierID(supplierID);
		setSupplierName(supplierName);
		setPhone(phone);
	}

	public int getSupplierID() {
		return supplierID;
	}

	public void setSupplierID(int supplierID) {
		if (supplierID <= 0)
			throw new IllegalArgumentException("Supplier ID must be positive");
		this.supplierID = supplierID;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		if (supplierName == null || supplierName.trim().isEmpty())
			throw new IllegalArgumentException("Supplier name is required");
		this.supplierName = supplierName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		if (phone == null || phone.trim().isEmpty())
			throw new IllegalArgumentException("Phone is required");
		this.phone = phone;
	}

	@Override
	public String toString() {
		return supplierName;
	}
}
