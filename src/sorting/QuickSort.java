package sorting;

import java.util.ArrayList;

import entity.Crop;

public class QuickSort {

    public void sort(ArrayList<Crop> crops,
                     int low,
                     int high) {

        if (low < high) {

            int pivot = partition(crops, low, high);

            sort(crops, low, pivot - 1);

            sort(crops, pivot + 1, high);

        }

    }

    private int partition(ArrayList<Crop> crops,
                          int low,
                          int high) {

        double pivot = crops.get(high).getPrice();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (crops.get(j).getPrice() <= pivot) {

                i++;

                Crop temp = crops.get(i);
                crops.set(i, crops.get(j));
                crops.set(j, temp);

            }

        }

        Crop temp = crops.get(i + 1);
        crops.set(i + 1, crops.get(high));
        crops.set(high, temp);

        return i + 1;

    }

}