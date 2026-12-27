package application;

import java.time.LocalDate;

public class Prescription {

	private int prescriptionID;
	private int customerID;
	private int doctorID;
	private LocalDate prescriptionDate;

	public Prescription(int prescriptionID, int customerID, int doctorID, LocalDate prescriptionDate) {

		setPrescriptionID(prescriptionID);
		setCustomerID(customerID);
		setDoctorID(doctorID);
		setPrescriptionDate(prescriptionDate);
	}

	public int getPrescriptionID() {
		return prescriptionID;
	}

	public void setPrescriptionID(int prescriptionID) {
		if (prescriptionID <= 0)
			throw new IllegalArgumentException("Prescription ID must be positive");
		this.prescriptionID = prescriptionID;
	}

	public int getCustomerID() {
		return customerID;
	}

	public void setCustomerID(int customerID) {
		if (customerID <= 0)
			throw new IllegalArgumentException("Customer ID must be positive");
		this.customerID = customerID;
	}

	public int getDoctorID() {
		return doctorID;
	}

	public void setDoctorID(int doctorID) {
		if (doctorID <= 0)
			throw new IllegalArgumentException("Doctor ID must be positive");
		this.doctorID = doctorID;
	}

	public LocalDate getPrescriptionDate() {
		return prescriptionDate;
	}

	public void setPrescriptionDate(LocalDate prescriptionDate) {
		if (prescriptionDate == null)
			throw new IllegalArgumentException("Prescription date is required");
		this.prescriptionDate = prescriptionDate;
	}
}
