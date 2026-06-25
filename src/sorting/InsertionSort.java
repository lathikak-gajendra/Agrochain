package sorting;

import java.util.ArrayList;

import entity.Crop;

public class InsertionSort {

    public void sortByPrice(ArrayList<Crop> crops) {

        for (int i = 1; i < crops.size(); i++) {

            Crop key = crops.get(i);

            int j = i - 1;

            while (j >= 0 &&
                    crops.get(j).getPrice() > key.getPrice()) {

                crops.set(j + 1, crops.get(j));

                j--;

            }

            crops.set(j + 1, key);

        }

    }

}