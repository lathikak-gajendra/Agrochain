package segmenttree;

public class SegmentTree {

    private int[] tree;
    private int[] array;
    private int n;

    // Constructor
    public SegmentTree(int[] array) {

        this.array = array;
        this.n = array.length;

        tree = new int[4 * n];

        buildTree(0, 0, n - 1);

    }

    // Build Segment Tree
    private void buildTree(int node,
                           int start,
                           int end) {

        if (start == end) {

            tree[node] = array[start];

        } else {

            int mid = (start + end) / 2;

            buildTree(2 * node + 1,
                    start,
                    mid);

            buildTree(2 * node + 2,
                    mid + 1,
                    end);

            tree[node] =
                    tree[2 * node + 1]
                    + tree[2 * node + 2];

        }

    }

    // Range Sum Query
    public int rangeQuery(int left,
                          int right) {

        return rangeQuery(0,
                0,
                n - 1,
                left,
                right);

    }

    private int rangeQuery(int node,
                           int start,
                           int end,
                           int left,
                           int right) {

        if (right < start || left > end) {

            return 0;

        }

        if (left <= start && end <= right) {

            return tree[node];

        }

        int mid = (start + end) / 2;

        int leftSum =
                rangeQuery(2 * node + 1,
                        start,
                        mid,
                        left,
                        right);

        int rightSum =
                rangeQuery(2 * node + 2,
                        mid + 1,
                        end,
                        left,
                        right);

        return leftSum + rightSum;

    }

    // Update Value
    public void update(int index,
                       int value) {

        update(0,
                0,
                n - 1,
                index,
                value);

    }

    private void update(int node,
                        int start,
                        int end,
                        int index,
                        int value) {

        if (start == end) {

            array[index] = value;

            tree[node] = value;

        } else {

            int mid = (start + end) / 2;

            if (index <= mid) {

                update(2 * node + 1,
                        start,
                        mid,
                        index,
                        value);

            } else {

                update(2 * node + 2,
                        mid + 1,
                        end,
                        index,
                        value);

            }

            tree[node] =
                    tree[2 * node + 1]
                    + tree[2 * node + 2];

        }

    }

    // Display Tree
    public void displayTree() {

        System.out.println("\nSegment Tree");

        for (int value : tree) {

            System.out.print(value + " ");

        }

        System.out.println();

    }

}