import java.util.*;

class Node {
    int value;
    Node left, right;

    public Node(int value) {
        this.value = value;
        left = right = null;
    }
}

class UniqueBinaryTree {
    Node root;

    void insert(int value) {
        root = insertRec(root, value);
    }

    Node insertRec(Node root, int value) {
        if (root == null) {
            root = new Node(value);
            return root;
        }
        if (value < root.value) {
            root.left = insertRec(root.left, value);
        } else if (value > root.value) {
            root.right = insertRec(root.right, value);
        }
        return root;
    }

    void inorder() {
        inorderRec(root);
    }
    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.value + " ");
            inorderRec(root.right);
        }
    }

    void preorder() {
        preorderRec(root);
    }
    void preorderRec(Node root) {
        if (root != null) {
            System.out.print(root.value + " ");
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    void postorder() {
        postorderRec(root);
    }
    void postorderRec(Node root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.print(root.value + " ");
        }
    }

    int height(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    void printTree() {
        int h = height(root);
        int maxNodes = (int) Math.pow(2, h) - 1;
        List<Node> currentLevel = new ArrayList<>();
        currentLevel.add(root);

        int level = 1;
        int spacing = maxNodes * 2;

        while (level <= h) {
            List<Node> nextLevel = new ArrayList<>();

            for (int i = 0; i < spacing / 2; i++) System.out.print(" ");

            for (Node node : currentLevel) {
                if (node != null) {
                    System.out.print(node.value);
                    nextLevel.add(node.left);
                    nextLevel.add(node.right);
                } else {
                    System.out.print(" ");
                    nextLevel.add(null);
                    nextLevel.add(null);
                }

                for (int i = 0; i < spacing; i++) System.out.print(" ");
            }
            System.out.println();

            spacing /= 2;
            currentLevel = nextLevel;
            level++;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        UniqueBinaryTree tree = new UniqueBinaryTree();

        tree.insert(5);
        tree.insert(3);
        tree.insert(7);
        tree.insert(2);
        tree.insert(4);

        System.out.println("Inorder traversal:");
        tree.inorder();

        System.out.println("\nPreorder traversal:");
        tree.preorder();

        System.out.println("\nPostorder traversal:");
        tree.postorder();

        System.out.println("\n\nStruktur Tree:");
        tree.printTree();
    }
}
