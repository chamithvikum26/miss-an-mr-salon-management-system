package lk.ijse.mamsproject1.model;

public class appointment {
    private int appointmentId;
    private String customerId;
    private String branchId;
    private int employee;
    private String date;
    private String time;
    private String status;

    public appointment() {
    }

    public appointment(int appointmentId, String customerId, String branchId, int employee, String date, String time, String status) {
        this.appointmentId = appointmentId;
        this.customerId = customerId;
        this.branchId = branchId;
        this.employee = employee;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public int getEmployee() {
        return employee;
    }

    public void setEmployee(int employee) {
        this.employee = employee;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "appointment{" + "appointmentId=" + appointmentId + ", " + "customerId=" + customerId + ", " + "branchId=" + branchId + ", " + "employee=" + employee + ", " + "date=" + date + ", " + "time=" + time + ", " + "status=" + status + '}';
    }
}
