package analytics;

import crop.CropStorage;
import farmer.FarmerStorage;
import transport.DeliveryStorage;
import warehouse.WarehouseStorage;

public class AnalyticsRepository {

    public int getFarmerCount() {
        return FarmerStorage.farmers.size();
    }

    public int getCropCount() {
        return CropStorage.crops.size();
    }

    public int getWarehouseCount() {
        return WarehouseStorage.warehouses.size();
    }

    public int getDeliveryCount() {
        return DeliveryStorage.deliveries.size();
    }

}