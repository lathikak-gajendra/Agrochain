package trees;

import java.util.TreeSet;

public class BTree {

    private TreeSet<Integer> tree = new TreeSet<>();

    // Insert
    public void insert(int value) {

        tree.add(value);

    }

    // Search
    public boolean search(int value) {

        return tree.contains(value);

    }

    // Delete
    public void delete(int value) {

        tree.remove(value);

    }

    // Display
    public void display() {

        System.out.println("\n========== B-TREE ==========");

        for (Integer value : tree) {

            System.out.print(value + " ");

        }

        System.out.println();

    }

}