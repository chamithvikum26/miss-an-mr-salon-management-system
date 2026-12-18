package lk.ijse.mamsproject1.model;

public class appointment_service {
    private int appointmentId;
    private int serviceId;

    public appointment_service() {
    }

    public appointment_service(int appointmentId, int serviceId) {
        this.appointmentId = appointmentId;
        this.serviceId = serviceId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    @Override
    public String toString() {
        return "appointment_service{" + "appointmentId=" + appointmentId + ", " + "serviceId=" + serviceId + '}';
    }
}
