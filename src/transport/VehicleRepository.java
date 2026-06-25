package transport;

import java.util.ArrayList;

import entity.Vehicle;

public class VehicleRepository {

    // Add Vehicle
    public void addVehicle(Vehicle vehicle) {

        VehicleStorage.vehicles.add(vehicle);

    }

    // Get All Vehicles
    public ArrayList<Vehicle> getAllVehicles() {

        return VehicleStorage.vehicles;

    }

    // Search Vehicle
    public Vehicle findVehicleById(String vehicleId) {

        for (Vehicle vehicle : VehicleStorage.vehicles) {

            if (vehicle.getVehicleId().equalsIgnoreCase(vehicleId)) {

                return vehicle;

            }

        }

        return null;

    }

    // Update Vehicle Availability
    public boolean updateVehicleAvailability(String vehicleId,
                                             boolean available) {

        Vehicle vehicle = findVehicleById(vehicleId);

        if (vehicle != null) {

            vehicle.setAvailable(available);

            return true;

        }

        return false;

    }

    // Delete Vehicle
    public boolean deleteVehicle(String vehicleId) {

        Vehicle vehicle = findVehicleById(vehicleId);

        if (vehicle != null) {

            VehicleStorage.vehicles.remove(vehicle);

            return true;

        }

        return false;

    }

}