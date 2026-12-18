package lk.ijse.mamsproject1.model;

public class paymentbill {
    private int billId;
    private int appointmentId;
    private double totalAmount;
    private String paymentMethod;
    private String paidAt;

    public paymentbill() {
    }

    public paymentbill(int billId, int appointmentId, double totalAmount, String paymentMethod, String paidAt) {
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.paidAt = paidAt;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(String paidAt) {
        this.paidAt = paidAt;
    }

    @Override
    public String toString() {
        return "paymentbill{" + "billId=" + billId + ", " + "appointmentId=" + appointmentId + ", " + "totalAmount=" + totalAmount + ", " + "paymentMethod=" + paymentMethod + ", " + "paidAt=" + paidAt + '}';
    }
}
