package lk.ijse.mamsproject1.model;

public class service {
    private int serviceId;
    private int categoryId;
    private String name;
    private double price;
    private int duration;

    public service() {
    }

    public service(int serviceId, int categoryId, String name, double price, int duration) {
        this.serviceId = serviceId;
        this.categoryId = categoryId;
        this.name = name;
        this.price = price;
        this.duration = duration;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "service{" + "serviceId=" + serviceId + ", " + "categoryId=" + categoryId + ", " + "name=" + name + ", " + "price=" + price + ", " + "duration=" + duration + '}';
    }
}
