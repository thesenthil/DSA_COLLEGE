class Node{
    int data;
    Node left;
    Node right; 
    Node(int data)
    {
        this.data=data;  //or data=data;
        this.left=null;  // or left=null;
        this.right=null; // or right=null;
    }
}
public class BinaryTree{
    Node root;
    public BinaryTree()
    {
        root=null; // initially the binary tree is empty
    }
    public void inordertraversal(Node node)
    {
        if(node!=null)
        {
            //inorder traversal: left, root, right
            inordertraversal(node.left); //L
            System.out.print(node.data + " "); //D
            inordertraversal(node.right); //R
        }
    }
    public void preordertraversal(Node node)
    {
        if(node!=null)
        {
            //preorder traversal: root, left, right
            System.out.print(node.data + " "); //D
            preordertraversal(node.left); //L
            preordertraversal(node.right); //R
        }
    }
    public void postordertraversal(Node node)
    {
        if(node!=null)
        {
            //postorder traversal: left, right, root
            postordertraversal(node.left); //L
            postordertraversal(node.right); //R
            System.out.print(node.data + " "); //D
        }
    }
    public static void main(String[] args) {
        BinaryTree tree= new BinaryTree();  // bt is empty binary tree
        System.out.println(tree.root);
        tree.root= new Node(10);
        System.out.println(tree.root);
        // pushing left and right child to the root node
        tree.root.left= new Node(20);
        tree.root.right= new Node(30);
        tree.root.left.left= new Node(40);
        tree.root.left.right= new Node(50);
        tree.root.right.left= new Node(60);
        tree.root.right.right= new Node(70);
        System.out.println("root node: " + tree.root.data);
        System.out.println("Left child of root: " + tree.root.left.data);
        System.out.println("Right child of root: " + tree.root.right.data);
        System.out.println("Left child of left child: " + tree.root.left.left.data);
        System.out.println("Right child of left child: " + tree.root.left.right.data);
        System.out.println("Left child of right child: " + tree.root.right.left.data);
        System.out.println("Right child of right child: " + tree.root.right.right.data);
        System.out.print("Inorder traversal: ");
        tree.inordertraversal(tree.root);
        System.out.println();
        System.out.print("Preorder traversal: ");
        tree.preordertraversal(tree.root);
        System.out.println();
        System.out.print("Postorder traversal: ");
        tree.postordertraversal(tree.root);
        System.out.println();
    }
}

        