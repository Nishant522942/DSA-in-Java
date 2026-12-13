public class Main {
    static class Node {
        int data; Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);
        if (value < root.data) root.left = insert(root.left, value);
        else if (value > root.data) root.right = insert(root.right, value);
        return root;
    }

    static boolean search(Node root, int value) {
        if (root == null) return false;
        if (root.data == value) return true;
        return value < root.data ? search(root.left, value) : search(root.right, value);
    }

    static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left); System.out.print(root.data + " "); inorder(root.right);
    }
    static void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " "); preorder(root.left); preorder(root.right);
    }
    static void postorder(Node root) {
        if (root == null) return;
        postorder(root.left); postorder(root.right); System.out.print(root.data + " ");
    }

    public static void main(String[] args) {
        Node root = null;
        for (int x : new int[]{8, 3, 10, 1, 6, 14}) root = insert(root, x);
        System.out.print("Inorder: "); inorder(root);
        System.out.print("\\nPreorder: "); preorder(root);
        System.out.print("\\nPostorder: "); postorder(root);
        System.out.println("\\nContains 6: " + search(root, 6));
    }
}
