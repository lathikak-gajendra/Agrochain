package sorting;

import java.util.ArrayList;

import entity.Crop;

public class SelectionSort {

    public void sortByPrice(ArrayList<Crop> crops) {

        int n = crops.size();

        for (int i = 0; i < n - 1; i++) {

            int min = i;

            for (int j = i + 1; j < n; j++) {

                if (crops.get(j).getPrice() < crops.get(min).getPrice()) {

                    min = j;

                }

            }

            Crop temp = crops.get(i);
            crops.set(i, crops.get(min));
            crops.set(min, temp);

        }

    }

}