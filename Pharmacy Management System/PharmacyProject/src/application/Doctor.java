package application;

public class Doctor {

	private int doctorID;
	private String doctorName;
	private String specialty;
	private String phone;

	public Doctor(int doctorID, String doctorName, String specialty, String phone) {
		setDoctorID(doctorID);
		setDoctorName(doctorName);
		setSpecialty(specialty);
		setPhone(phone);
	}

	public int getDoctorID() {
		return doctorID;
	}

	public void setDoctorID(int doctorID) {
		if (doctorID <= 0)
			throw new IllegalArgumentException("Doctor ID must be positive");
		this.doctorID = doctorID;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		if (doctorName == null || doctorName.trim().isEmpty())
			throw new IllegalArgumentException("Doctor name is required");
		this.doctorName = doctorName;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		if (specialty == null || specialty.trim().isEmpty())
			throw new IllegalArgumentException("Specialty is required");
		this.specialty = specialty;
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
		return doctorName;
	}
}
