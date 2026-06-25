package searching;

import java.util.ArrayList;

import entity.Crop;
import entity.Delivery;
import entity.Farmer;
import entity.Warehouse;

public class LinearSearch {

    // Search Farmer
    public Farmer searchFarmer(ArrayList<Farmer> farmers,
                               String farmerId) {

        for (Farmer farmer : farmers) {

            if (farmer.getFarmerId().equalsIgnoreCase(farmerId)) {

                return farmer;

            }

        }

        return null;
    }

    // Search Crop
    public Crop searchCrop(ArrayList<Crop> crops,
                           String batchId) {

        for (Crop crop : crops) {

            if (crop.getBatchId().equalsIgnoreCase(batchId)) {

                return crop;

            }

        }

        return null;
    }

    // Search Warehouse
    public Warehouse searchWarehouse(ArrayList<Warehouse> warehouses,
                                     String warehouseId) {

        for (Warehouse warehouse : warehouses) {

            if (warehouse.getWarehouseId().equalsIgnoreCase(warehouseId)) {

                return warehouse;

            }

        }

        return null;
    }

    // Search Delivery
    public Delivery searchDelivery(ArrayList<Delivery> deliveries,
                                   String deliveryId) {

        for (Delivery delivery : deliveries) {

            if (delivery.getDeliveryId().equalsIgnoreCase(deliveryId)) {

                return delivery;

            }

        }

        return null;
    }

}