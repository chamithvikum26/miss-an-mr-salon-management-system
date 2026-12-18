package lk.ijse.mamsproject1.model;

public class employee {
    private int employeeId;
    private String branchId;
    private String name;
    private String jobRole;
    private String phone;
    private String date;

    public employee() {
    }

    public employee(int employeeId, String branchId, String name, String jobRole, String phone, String date) {
        this.employeeId = employeeId;
        this.branchId = branchId;
        this.name = name;
        this.jobRole = jobRole;
        this.phone = phone;
        this.date = date;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "employee{" + "employeeId=" + employeeId + ", " + "branchId=" + branchId + ", " + "name=" + name + ", " + "jobRole=" + jobRole + ", " + "phone=" + phone + ", " + "date=" + date + '}';
    }
}
