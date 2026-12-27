package application;

public class SaleDetails {
	private int saleID;
	private int productID;
	private int quantity;
	private double unitPrice;

	public SaleDetails(int saleID, int productID, int quantity, double unitPrice) {

		setSaleID(saleID);
		setProductID(productID);
		setQuantity(quantity);
		setUnitPrice(unitPrice);
	}

	public int getSaleID() {
		return saleID;
	}

	public void setSaleID(int saleID) {
		if (saleID <= 0)
			throw new IllegalArgumentException("Sale ID must be positive");
		this.saleID = saleID;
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

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		if (unitPrice < 0)
			throw new IllegalArgumentException("Unit price cannot be negative");
		this.unitPrice = unitPrice;
	}
}
