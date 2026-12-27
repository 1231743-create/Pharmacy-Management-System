package application;

import java.time.LocalDate;

public class Product {

    private int productID;
    private String productName;
    private LocalDate expiryDate;
    private double price;
    private int categoryID;

    public Product(int productID,String productName,double price,int categoryID,LocalDate expiryDate) {

        setProductID(productID);
        setProductName(productName);
        setPrice(price);
        setCategoryID(categoryID);
        setExpiryDate(expiryDate);
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        if(productID <= 0)
            throw new IllegalArgumentException("Product ID must be positive");
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if(productName == null || productName.trim().isEmpty())
            throw new IllegalArgumentException("Product name is required");
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if(price < 0)
            throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        if(categoryID <= 0)
            throw new IllegalArgumentException("Category ID must be positive");
        this.categoryID = categoryID;
    }

    
    public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	@Override
    public String toString() {
        return productName;
    }
    
}
