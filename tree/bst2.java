//BST-> BT+3 rules.
// 1. first data should be root.
// 2.Data inserting if less than root then will be inserted on left of the root.
// 3.if data inserting if greater than root then will be inserted at right of the root.
// BST does not contain duplicate elements.
class Binarysearchtree{
    static class Node{
        int data; 
        Node right;
        Node left;
        Node(int data){
            this.data= data;
            left=right=null;
        }
    }

    Node root;
    Binarysearchtree(){
        root=null;
    }
    public Node insert(Node node,int data){
       if(node==null)  node = new Node(data);
       else if(data<node.data) node.left = insert(node.left,data); 
       else if(data>node.data) node.right = insert(node.right,data);
       return node;
    }
    public static void main(String[] args) {
        Binarysearchtree bst = new Binarysearchtree();
        bst.root = bst.insert(bst.root, 25);
        bst.root = bst.insert(bst.root, 19);
        bst.root = bst.insert(bst.root, 90);

    
    }
}
// if data sequence is in sorting order then  then it follows bsts worst case that is skewed tree.since  it is a search tree that will give the worst case for  binary search  tree.