/* 
class node{
    int data;
    node left;
    node right;

    public node(int data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}*/

/*class Node {
    int data;
    Node left;
    Node right;   
}
public class BinaryTree{
    public static void main(String[] args) {
        int a=100;
        Node myNode= new Node();
        System.out.println(myNode);
    }
} 
*/

/*class Node {
    int data;
    Node left;
    Node right;   
}

public class BinaryTree{
    public static void main(String[] args) {
        Node firstNode= new Node();   //firstNode is reference variable which is storing the address of the object created by new keyword
        firstNode.data=100;
        firstNode.left=null;
        firstNode.right=null;
        Node secondNode= new Node(); //secondNode is reference variable which is storing the address of the object created by new keyword
        secondNode.data=200;
        secondNode.left=null;
        secondNode.right=null;
        
    }
} */

    class Node {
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
    public class BinaryTree1{
        Node root;  // stores the address of the root/1st node of the tree
                   // every tree will have only one root node
        public static void main(String[] args) {
            Node firstNode= new Node(100);   //firstNode is reference variable which is storing the address of the object created by new keyword
            System.out.println(firstNode.data);
            Node secondNode= new Node(200); //secondNode is reference variable which is storing the address of the object created by new keyword
            System.out.println(secondNode.data);
        }
    }  
    


    