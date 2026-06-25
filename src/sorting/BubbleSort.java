package sorting;

import java.util.ArrayList;

import entity.Crop;

public class BubbleSort {

    public void sortByPrice(ArrayList<Crop> crops) {

        int n = crops.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (crops.get(j).getPrice() > crops.get(j + 1).getPrice()) {

                    Crop temp = crops.get(j);
                    crops.set(j, crops.get(j + 1));
                    crops.set(j + 1, temp);

                }

            }

        }

    }

}