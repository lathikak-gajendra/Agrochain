package entity;

public class Vehicle {

    private String vehicleId;
    private String vehicleType;
    private String driverName;
    private boolean available;

    public Vehicle() {
    }

    public Vehicle(String vehicleId, String vehicleType, String driverName, boolean available) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.driverName = driverName;
        this.available = available;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Vehicle ID : " + vehicleId +
                "\nType       : " + vehicleType +
                "\nDriver     : " + driverName +
                "\nAvailable  : " + available;
    }
}