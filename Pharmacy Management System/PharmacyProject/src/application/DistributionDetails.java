package application;

public class DistributionDetails {
	private int distributionID;
	private int productID;
	private int quantity;

	public DistributionDetails(int distributionID, int productID, int quantity) {

		setDistributionID(distributionID);
		setProductID(productID);
		setQuantity(quantity);
	}

	public int getDistributionID() {
		return distributionID;
	}

	public void setDistributionID(int distributionID) {
		if (distributionID <= 0)
			throw new IllegalArgumentException("Distribution ID must be positive");
		this.distributionID = distributionID;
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
}
