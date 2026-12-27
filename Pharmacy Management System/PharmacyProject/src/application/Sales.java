package application;

import java.time.LocalDate;

public class Sales {

    private int salesID;
    private LocalDate saleDate;
    private double totalAmount;
    private int customerID;
    private int employeeID;
    private int branchID;

    public Sales(int salesID,
                 LocalDate saleDate,
                 double totalAmount,
                 int customerID,
                 int employeeID,
                 int branchID) {

        setSalesID(salesID);
        setSaleDate(saleDate);
        setTotalAmount(totalAmount);
        setCustomerID(customerID);
        setEmployeeID(employeeID);
        setBranchID(branchID);
    }

    public int getSalesID() {
        return salesID;
    }

    public void setSalesID(int salesID) {
        if(salesID <= 0)
            throw new IllegalArgumentException("Sales ID must be positive");
        this.salesID = salesID;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        if(saleDate == null)
            throw new IllegalArgumentException("Sale date is required");
        this.saleDate = saleDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        if(totalAmount < 0)
            throw new IllegalArgumentException("Amount cannot be negative");
        this.totalAmount = totalAmount;
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        if(customerID <= 0)
            throw new IllegalArgumentException("Customer ID must be positive");
        this.customerID = customerID;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        if(employeeID <= 0)
            throw new IllegalArgumentException("Employee ID must be positive");
        this.employeeID = employeeID;
    }

    public int getBranchID() {
        return branchID;
    }

    public void setBranchID(int branchID) {
        if(branchID <= 0)
            throw new IllegalArgumentException("Branch ID must be positive");
        this.branchID = branchID;
    }
}
