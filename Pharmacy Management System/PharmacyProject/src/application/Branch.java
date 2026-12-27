package application;

public class Branch {

	private int branchID;
	private String branchName;
	private String location;

	public Branch(int branchID, String branchName, String location) {
		setBranchID(branchID);
		setBranchName(branchName);
		setLocation(location);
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

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		if (branchName == null || branchName.trim().isEmpty()) {
			throw new IllegalArgumentException("Branch name is required");
		}
		this.branchName = branchName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		if (location == null || location.trim().isEmpty()) {
			throw new IllegalArgumentException("Location is required");
		}
		this.location = location;
	}

}
