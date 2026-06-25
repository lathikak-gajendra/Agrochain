package searching;

import java.util.ArrayList;

import entity.Crop;

public class BinarySearch {

    // Binary Search on Crop Batch ID
    public Crop searchCrop(ArrayList<Crop> crops,
                           String batchId) {

        int low = 0;
        int high = crops.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            Crop crop = crops.get(mid);

            int result = crop.getBatchId().compareToIgnoreCase(batchId);

            if (result == 0) {

                return crop;

            }

            else if (result < 0) {

                low = mid + 1;

            }

            else {

                high = mid - 1;

            }

        }

        return null;

    }

}