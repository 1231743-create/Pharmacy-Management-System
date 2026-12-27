package application;

public class Customer {

	private int customerID;
	private String customerName;
	private String phone;

	public Customer(int customerID, String customerName,
			String phone) {

		setCustomerID(customerID);
		setCustomerName(customerName);
		setPhone(phone);
	}

	public int getCustomerID() {
		return customerID;
	}

	public void setCustomerID(int customerID) {
		if (customerID <= 0) {
			throw new IllegalArgumentException("Customer ID must be positive");
		}
		this.customerID = customerID;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		if (customerName == null || customerName.trim().isEmpty()) {
			throw new IllegalArgumentException("Customer name is required");
		}
		this.customerName = customerName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		if (phone == null || phone.trim().isEmpty()) {
			throw new IllegalArgumentException("Phone is required");
		}
		this.phone = phone;
	}

}
