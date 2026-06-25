package sorting;

import java.util.ArrayList;

import entity.Crop;

public class MergeSort {

    public void sort(ArrayList<Crop> crops, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            sort(crops, left, mid);

            sort(crops, mid + 1, right);

            merge(crops, left, mid, right);

        }

    }

    private void merge(ArrayList<Crop> crops,
                       int left,
                       int mid,
                       int right) {

        ArrayList<Crop> temp = new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {

            if (crops.get(i).getPrice()
                    <= crops.get(j).getPrice()) {

                temp.add(crops.get(i++));

            } else {

                temp.add(crops.get(j++));

            }

        }

        while (i <= mid) {

            temp.add(crops.get(i++));

        }

        while (j <= right) {

            temp.add(crops.get(j++));

        }

        for (int k = 0; k < temp.size(); k++) {

            crops.set(left + k, temp.get(k));

        }

    }

}