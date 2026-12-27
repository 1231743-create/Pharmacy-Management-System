package application;

public class Employee {

	private int employeeID;
	private String employeeName;
	private String position;
	private String phone;
	private double salary;
	private int branchID;

	public Employee(int employeeID, String employeeName, String position, double salary, int branchID,String phone) {
		setEmployeeID(employeeID);
		setEmployeeName(employeeName);
		setPosition(position);
		setSalary(salary);
		setBranchID(branchID);
		setPhone(phone);
	}

	public int getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(int employeeID) {
		if (employeeID <= 0) {
			throw new IllegalArgumentException("Employee ID must be positive");
		}
		this.employeeID = employeeID;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		if (employeeName == null || employeeName.trim().isEmpty()) {
			throw new IllegalArgumentException("Employee name is required");
		}
		this.employeeName = employeeName;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		if (position == null || position.trim().isEmpty()) {
			throw new IllegalArgumentException("Position is required");
		}
		this.position = position;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if (salary <= 0) {
			throw new IllegalArgumentException("Salary must be positive");
		}
		this.salary = salary;
	}

	public int getBranchID() {
		return branchID;
	}

	public void setBranchID(int branchID) {
		if (branchID <= 0) {
			throw new IllegalArgumentException("Branch ID must be positive");
		}
		this.branchID = branchID;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
	
}
