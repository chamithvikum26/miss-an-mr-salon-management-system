package lk.ijse.mamsproject1.model;

public class service_category {
    private int categoryId;
    private String name;

    public service_category() {
    }

    public service_category(int categoryId, String name) {
        this.categoryId = categoryId;
        this.name = name;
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

    @Override
    public String toString() {
        return "service_category{" + "categoryId=" + categoryId + ", " + "name=" + name + '}';
    }
}
