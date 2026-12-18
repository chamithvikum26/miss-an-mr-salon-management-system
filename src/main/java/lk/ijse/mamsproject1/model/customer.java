package lk.ijse.mamsproject1.model;

public class customer {
    private String customerId;
    private String name;
    private String phone;
    private String gender;
    private String email;

    public customer() {
    }

    public customer(String customerId, String name, String phone, String gender, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.gender = gender;
        this.email = email;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "customer{" + "customerId=" + customerId + ", " + "name=" + name + ", " + "phone=" + phone + ", " + "gender=" + gender + ", " + "email=" + email + '}';
    }
}
