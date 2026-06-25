package trees;

public class AVLTree {

    class Node {

        int data;
        int height;

        Node left;
        Node right;

        Node(int data) {

            this.data = data;
            this.height = 1;

        }

    }

    private Node root;

    private int height(Node node) {

        if (node == null) {

            return 0;

        }

        return node.height;

    }

    private int getBalance(Node node) {

        if (node == null) {

            return 0;

        }

        return height(node.left) - height(node.right);

    }

    private Node rightRotate(Node y) {

        Node x = y.left;

        Node t2 = x.right;

        x.right = y;

        y.left = t2;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;

    }

    private Node leftRotate(Node x) {

        Node y = x.right;

        Node t2 = y.left;

        y.left = x;

        x.right = t2;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;

    }

    public void insert(int data) {

        root = insert(root, data);

    }

    private Node insert(Node node, int data) {

        if (node == null) {

            return new Node(data);

        }

        if (data < node.data) {

            node.left = insert(node.left, data);

        }

        else if (data > node.data) {

            node.right = insert(node.right, data);

        }

        else {

            return node;

        }

        node.height = Math.max(height(node.left),
                height(node.right)) + 1;

        int balance = getBalance(node);

        if (balance > 1 && data < node.left.data) {

            return rightRotate(node);

        }

        if (balance < -1 && data > node.right.data) {

            return leftRotate(node);

        }

        if (balance > 1 && data > node.left.data) {

            node.left = leftRotate(node.left);

            return rightRotate(node);

        }

        if (balance < -1 && data < node.right.data) {

            node.right = rightRotate(node.right);

            return leftRotate(node);

        }

        return node;

    }

    public void inorder() {

        inorder(root);

        System.out.println();

    }

    private void inorder(Node node) {

        if (node != null) {

            inorder(node.left);

            System.out.print(node.data + " ");

            inorder(node.right);

        }

    }

}