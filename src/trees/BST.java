package trees;

public class BST {

    class Node {

        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }

    }

    private Node root;

    // Insert
    public void insert(int data) {

        root = insert(root, data);

    }

    private Node insert(Node root, int data) {

        if (root == null) {

            return new Node(data);

        }

        if (data < root.data) {

            root.left = insert(root.left, data);

        }

        else if (data > root.data) {

            root.right = insert(root.right, data);

        }

        return root;

    }

    // Search
    public boolean search(int data) {

        return search(root, data);

    }

    private boolean search(Node root, int data) {

        if (root == null) {

            return false;

        }

        if (root.data == data) {

            return true;

        }

        if (data < root.data) {

            return search(root.left, data);

        }

        return search(root.right, data);

    }

    // Inorder Traversal
    public void inorder() {

        inorder(root);

        System.out.println();

    }

    private void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            System.out.print(root.data + " ");

            inorder(root.right);

        }

    }

}