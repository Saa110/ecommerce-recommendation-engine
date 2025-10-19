public class BinarySearchTree {
    private class Node {
        int key;
        Product product;
        Node left, right;

        public Node(int key, Product product) {
            this.key = key;
            this.product = product;
            left = right = null;
        }
    }

    private Node root;

    public BinarySearchTree() {
        root = null;
    }

    public void insert(int key, Product product) {
        root = insertRec(root, key, product);
    }

    private Node insertRec(Node root, int key, Product product) {
        if (root == null) {
            root = new Node(key, product);
            return root;
        }
        if (key < root.key) {
            root.left = insertRec(root.left, key, product);
        } else if (key > root.key) {
            root.right = insertRec(root.right, key, product);
        }
        return root;
    }

    public Product search(int key) {
        return searchRec(root, key);
    }

    private Product searchRec(Node root, int key) {
        if (root == null || root.key == key) {
            return root != null ? root.product : null;
        }
        return key < root.key ? searchRec(root.left, key) : searchRec(root.right, key);
    }

    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private Node deleteRec(Node root, int key) {
        if (root == null) {
            return root;
        }
        if (key < root.key) {
            root.left = deleteRec(root.left, key);
        } else if (key > root.key) {
            root.right = deleteRec(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    private int minValue(Node root) {
        int minValue = root.key;
        while (root.left != null) {
            minValue = root.left.key;
            root = root.left;
        }
        return minValue;
    }
}