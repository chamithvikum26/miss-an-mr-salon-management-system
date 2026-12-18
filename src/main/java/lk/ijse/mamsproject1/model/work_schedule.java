package lk.ijse.mamsproject1.model;

public class work_schedule {
    private int scheduleId;
    private int employeeId;
    private String startTime;
    private String endTime;

    public work_schedule() {
    }

    public work_schedule(int scheduleId, int employeeId, String startTime, String endTime) {
        this.scheduleId = scheduleId;
        this.employeeId = employeeId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(int scheduleId) {
        this.scheduleId = scheduleId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "work_schedule{" + "scheduleId=" + scheduleId + ", " + "employeeId=" + employeeId + ", " + "startTime=" + startTime + ", " + "endTime=" + endTime + '}';
    }
}
