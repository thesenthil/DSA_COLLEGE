 class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BinarySearchTree {
    Node root;

    BinarySearchTree() {
        this.root = null;
    }

    // Insert wrapper
    public void insertData(int data) {
        root = insertData(root, data);
    }

    // Recursive insert function
    public Node insertData(Node root, int data) {

        if (root == null) {
            return new Node(data);
        }

        if (data < root.data) {
            root.left = insertData(root.left, data);
        } 
        else if (data > root.data) {
            root.right = insertData(root.right, data);
        }

        return root;
    }

    // Inorder traversal
    public void inordertraversal(Node node) {
        if (node == null) return;

        inordertraversal(node.left);
        System.out.print(node.data + " ");
        inordertraversal(node.right);
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        bst.insertData(20);
        bst.insertData(49);
        bst.insertData(18);
        bst.insertData(57);
        bst.insertData(10);
        bst.insertData(17);
        bst.insertData(27);
        bst.insertData(32);
        bst.insertData(46);
        bst.insertData(45);

        bst.inordertraversal(bst.root);
    }
}