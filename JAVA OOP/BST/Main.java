package BST;

// Complete Binary Search Tree Program

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BST {
    Node root;

    // INSERT into BST
    Node insert(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }

        if (data < root.data)
            root.left = insert(root.left, data);
        else if (data > root.data)
            root.right = insert(root.right, data);

        return root;
    }

    // INORDER: Left - Root - Right
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // PREORDER: Root - Left - Right
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // POSTORDER: Left - Right - Root
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    // PRINT LEAF NODES
    void printLeafNodes(Node root) {
        if (root == null)
            return;

        if (root.left == null && root.right == null) {
            System.out.print(root.data + " ");
        }

        printLeafNodes(root.left);
        printLeafNodes(root.right);
    }

    // SEARCH in BST
    boolean search(Node root, int key) {
        if (root == null)
            return false;
        if (root.data == key)
            return true;

        if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    // PRINT parent & child of a given node
    void printParentAndChildren(Node root, int key) {
        Node parent = null;
        Node current = root;

        // search for the node and track parent
        while (current != null && current.data != key) {
            parent = current;
            if (key < current.data)
                current = current.left;
            else
                current = current.right;
        }

        if (current == null) {
            System.out.println("Node not found!");
            return;
        }

        // Parent
        if (parent == null)
            System.out.println("\nParent: None (this is root)");
        else
            System.out.println("\nParent: " + parent.data);

        // Children
        System.out.println("Left Child: " +
                (current.left != null ? current.left.data : "None"));

        System.out.println("Right Child: " +
                (current.right != null ? current.right.data : "None"));
    }
}

public class Main {
    public static void main(String[] args) {
        BST tree = new BST();

        // Insert sample values
        int[] values = { 50, 30, 70, 20, 40, 60, 80 };
        for (int v : values) {
            tree.root = tree.insert(tree.root, v);
        }

        System.out.println("Inorder Traversal:");
        tree.inorder(tree.root);

        System.out.println("\nPreorder Traversal:");
        tree.preorder(tree.root);

        System.out.println("\nPostorder Traversal:");
        tree.postorder(tree.root);

        System.out.println("\n\nLeaf Nodes:");
        tree.printLeafNodes(tree.root);

        System.out.println("\n\nSearch 40: " + tree.search(tree.root, 40));
        System.out.println("Search 90: " + tree.search(tree.root, 90));

        System.out.println("\nParent & Children of 30:");
        tree.printParentAndChildren(tree.root, 30);
    }
}
