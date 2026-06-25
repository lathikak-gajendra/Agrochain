package entity;

public class Warehouse {

    private String warehouseId;
    private String location;
    private int capacity;
    private int availableSpace;

    public Warehouse() {
    }

    public Warehouse(String warehouseId, String location, int capacity, int availableSpace) {
        this.warehouseId = warehouseId;
        this.location = location;
        this.capacity = capacity;
        this.availableSpace = availableSpace;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getAvailableSpace() {
        return availableSpace;
    }

    public void setAvailableSpace(int availableSpace) {
        this.availableSpace = availableSpace;
    }

    @Override
    public String toString() {
        return "Warehouse ID : " + warehouseId +
                "\nLocation     : " + location +
                "\nCapacity     : " + capacity +
                "\nAvailable    : " + availableSpace;
    }
}