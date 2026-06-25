package fenwick;

public class FenwickTree {

    private int[] tree;
    private int size;

    // Constructor
    public FenwickTree(int size) {

        this.size = size;
        tree = new int[size + 1];

    }

    // Build Tree
    public void buildTree(int[] array) {

        for (int i = 0; i < array.length; i++) {

            update(i + 1, array[i]);

        }

    }

    // Update Value
    public void update(int index, int value) {

        while (index <= size) {

            tree[index] += value;

            index += index & (-index);

        }

    }

    // Prefix Sum
    public int getPrefixSum(int index) {

        int sum = 0;

        while (index > 0) {

            sum += tree[index];

            index -= index & (-index);

        }

        return sum;

    }

    // Range Sum
    public int getRangeSum(int left, int right) {

        return getPrefixSum(right)
                - getPrefixSum(left - 1);

    }

    // Display Tree
    public void displayTree() {

        System.out.println("\nFenwick Tree");

        for (int i = 1; i <= size; i++) {

            System.out.print(tree[i] + " ");

        }

        System.out.println();

    }

}