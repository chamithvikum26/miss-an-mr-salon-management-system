package lk.ijse.mamsproject1.model;

public class branch {
    private String branchId;
    private String name;
    private String location;
    private String phone;

    public branch() {
    }

    public branch(String branchId, String name, String location, String phone) {
        this.branchId = branchId;
        this.name = name;
        this.location = location;
        this.phone = phone;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "branch{" + "branchId=" + branchId + ", " + "name=" + name + ", " + "location=" + location + ", " + "phone=" + phone + '}';
    }
}
