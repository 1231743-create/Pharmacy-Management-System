package application;

public class InsuranceCompany {

    private int insuranceID;
    private int branchID;
    private String companyName;
    private String phone;

    public InsuranceCompany(int insuranceID,
                            String companyName,
                            String phone,
                            int branchID) {

        setInsuranceID(insuranceID);
        setCompanyName(companyName);
        setPhone(phone);
        setBranchID(branchID);
    }

    public int getInsuranceID() {
        return insuranceID;
    }

    public void setInsuranceID(int insuranceID) {
        if (insuranceID <= 0) {
            throw new IllegalArgumentException("Insurance ID must be positive");
        }
        this.insuranceID = insuranceID;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        this.companyName = companyName;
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

    public int getBranchID() {
        return branchID;
    }

    public void setBranchID(int branchID) {
        if (branchID <= 0) {
            throw new IllegalArgumentException("Branch ID must be positive");
        }
        this.branchID = branchID;
    }

    @Override
    public String toString() {
        return companyName;
    }
}
