package application;

import java.time.LocalDate;

public class Payment {

	private int paymentID;
	private int saleID;
	private LocalDate paymentDate;
	private double amount;

	public Payment(int paymentID, int saleID, LocalDate paymentDate, double amount) {

		setPaymentID(paymentID);
		setSaleID(saleID);
		setPaymentDate(paymentDate);
		setAmount(amount);
	}

	public int getPaymentID() {
		return paymentID;
	}

	public void setPaymentID(int paymentID) {
		if (paymentID <= 0)
			throw new IllegalArgumentException("Payment ID must be positive");
		this.paymentID = paymentID;
	}

	public int getSaleID() {
		return saleID;
	}

	public void setSaleID(int saleID) {
		if (saleID <= 0)
			throw new IllegalArgumentException("Sale ID must be positive");
		this.saleID = saleID;
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDate paymentDate) {
		if (paymentDate == null)
			throw new IllegalArgumentException("Payment date is required");
		this.paymentDate = paymentDate;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		if (amount < 0)
			throw new IllegalArgumentException("Amount cannot be negative");
		this.amount = amount;
	}

}
