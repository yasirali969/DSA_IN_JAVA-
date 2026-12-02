
public class AVLTree {

    // Node class
    static class Node {
        int data;
        int height;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }

    Node root;

    // 1. Get height
    int height(Node node) {
        if (node == null)
            return 0;

        return node.height;
    }

    // 2. Calculate balance factor
    int getBalance(Node node) {
        if (node == null)
            return 0;

        return height(node.left) - height(node.right);
    }

    // 3. Update height
    void updateHeight(Node node) {
        node.height = 1 + Math.max(
            height(node.left),
            height(node.right)
        );
    }

    // 4. Right Rotation (LL Case)
    Node rightRotate(Node y) {

        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // 5. Left Rotation (RR Case)
    Node leftRotate(Node x) {

        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // 6. Insert node
    Node insert(Node node, int key) {

        // Normal BST insertion
        if (node == null)
            return new Node(key);

        if (key < node.data)
            node.left = insert(node.left, key);

        else if (key > node.data)
            node.right = insert(node.right, key);

        else
            return node; // Ignore duplicates

        // Update height
        updateHeight(node);

        // Calculate balance factor
        int balance = getBalance(node);

        // LL Case
        if (balance > 1 && key < node.left.data)
            return rightRotate(node);

        // RR Case
        if (balance < -1 && key > node.right.data)
            return leftRotate(node);

        // LR Case
        if (balance > 1 && key > node.left.data) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Case
        if (balance < -1 && key < node.right.data) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // 7. Search
    boolean search(Node node, int key) {

        if (node == null)
            return false;

        if (node.data == key)
            return true;

        if (key < node.data)
            return search(node.left, key);

        return search(node.right, key);
    }

    // 8. Find minimum node
    Node findMin(Node node) {

        while (node.left != null)
            node = node.left;

        return node;
    }

    // 9. Delete node
    Node delete(Node node, int key) {

        if (node == null)
            return null;

        // Normal BST deletion
        if (key < node.data) {
            node.left = delete(node.left, key);
        }

        else if (key > node.data) {
            node.right = delete(node.right, key);
        }

        else {

            // Case 1 and 2: zero or one child
            if (node.left == null)
                return node.right;

            else if (node.right == null)
                return node.left;

            // Case 3: two children
            Node successor = findMin(node.right);

            node.data = successor.data;

            node.right = delete(node.right, successor.data);
        }

        // Update height
        updateHeight(node);

        // Calculate balance factor
        int balance = getBalance(node);

        // LL Case
        if (balance > 1 && getBalance(node.left) >= 0)
            return rightRotate(node);

        // LR Case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RR Case
        if (balance < -1 && getBalance(node.right) <= 0)
            return leftRotate(node);

        // RL Case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // 10. Inorder traversal
    void inorder(Node node) {

        if (node == null)
            return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    // 11. Preorder traversal
    void preorder(Node node) {

        if (node == null)
            return;

        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // 12. Postorder traversal
    void postorder(Node node) {

        if (node == null)
            return;

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // 13. Count leaf nodes
    int countLeaves(Node node) {

        if (node == null)
            return 0;

        if (node.left == null && node.right == null)
            return 1;

        return countLeaves(node.left)
             + countLeaves(node.right);
    }

    // 14. Display height and balance factor of every node
    void displayDetails(Node node) {

        if (node == null)
            return;

        System.out.println(
            "Node: " + node.data +
            " | Height: " + node.height +
            " | BF: " + getBalance(node)
        );

        displayDetails(node.left);
        displayDetails(node.right);
    }

    // 15. Verify AVL property
    boolean isAVL(Node node) {

        if (node == null)
            return true;

        int balance = getBalance(node);

        if (balance < -1 || balance > 1)
            return false;

        return isAVL(node.left) && isAVL(node.right);
    }

    // 16. Count nodes with BF = 0
    int countZeroBalance(Node node) {

        if (node == null)
            return 0;

        int count = 0;

        if (getBalance(node) == 0)
            count = 1;

        return count
             + countZeroBalance(node.left)
             + countZeroBalance(node.right);
    }

    // 17. Display tree (sideways)
    void displayTree(Node node, int level) {

        if (node == null)
            return;

        displayTree(node.right, level + 1);

        for (int i = 0; i < level; i++)
            System.out.print("    ");

        System.out.println(node.data);

        displayTree(node.left, level + 1);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        int[] values = {45, 25, 65, 15, 35, 55, 75};

        System.out.println("=== AVL INSERTION ===");

        for (int value : values) {
            tree.root = tree.insert(tree.root, value);

            System.out.println("\nInserted: " + value);
            tree.displayTree(tree.root, 0);
        }

        // Search
        System.out.println("\n=== SEARCH ===");

        System.out.println(
            "Search 35: " + tree.search(tree.root, 35)
        );

        // Additional insertions
        System.out.println("\n=== ADDITIONAL INSERTIONS ===");

        tree.root = tree.insert(tree.root, 10);
        tree.root = tree.insert(tree.root, 5);

        tree.displayTree(tree.root, 0);

        // Deletion
        System.out.println("\n=== DELETION ===");

        int[] deleteValues = {65, 20, 30, 50};

        for (int value : deleteValues) {

            tree.root = tree.delete(tree.root, value);

            System.out.println("\nDeleted: " + value);
            tree.displayTree(tree.root, 0);
        }

        // Traversals
        System.out.println("\n=== TRAVERSALS ===");

        System.out.print("Inorder: ");
        tree.inorder(tree.root);

        System.out.print("\nPreorder: ");
        tree.preorder(tree.root);

        System.out.print("\nPostorder: ");
        tree.postorder(tree.root);

        // Extra operations
        System.out.println("\n\n=== TREE INFORMATION ===");

        System.out.println(
            "Tree Height: " + tree.height(tree.root)
        );

        System.out.println(
            "Leaf Nodes: " + tree.countLeaves(tree.root)
        );

        System.out.println(
            "Nodes with BF 0: " +
            tree.countZeroBalance(tree.root)
        );

        System.out.println("\nNode Details:");
        tree.displayDetails(tree.root);

        System.out.println(
            "\nIs Valid AVL Tree? " + tree.isAVL(tree.root)
        );
    }
}
