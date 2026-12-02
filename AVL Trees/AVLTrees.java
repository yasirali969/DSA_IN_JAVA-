import java.util.LinkedList;
import java.util.Queue;

class AVLTrees{
    static class Node{
        int data;
        Node left;
        Node right;
        int height;
        Node(int value){
            this.data = value;
            this.left = null;
            this.right= null;
            this.height = 1;
        }
    }
    Node root;
    int size;
        AVLTrees(){
            root = null;
            size = 0;
        }

        int Height(Node node){
            if(node == null){
                return 0;
            }
            return node.height;
        }

        int getBalance(Node node){
            if(node == null){
                return 0;
            }

            return Height(node.left)- Height(node.right);
        }

        void updateHeight(Node node){
            node.height = 1 + Math.max(
                Height(node.left),
                Height(node.right)
                );
        }

        Node rightRotate(Node y){
            Node x = y.left;
            Node T2 = x.right;

            x.right = y;
            y.left = T2;

            updateHeight(y);
            updateHeight(x);

            return x;
        }

        Node leftRotate(Node x){

            Node y = x.right;
            Node T2= y.left;

            y.left = x;
            x.right = T2;

            updateHeight(x);
            updateHeight(y);

            return y;
        }

        Node rebalance(Node node){
            updateHeight(node);

            int balance = getBalance(node);
        
        // LL case
        if (balance > 1 &&
            getBalance(node.left) >= 0) {

            return rightRotate(node);
        }

        // LR Case
        if (balance > 1 &&
            getBalance(node.left) < 0) {

            node.left = leftRotate(node.left);

            return rightRotate(node);
        }

        // RR Case
        if (balance < -1 &&
            getBalance(node.right) <= 0) {

            return leftRotate(node);
        }

        // RL Case
        if (balance < -1 &&
            getBalance(node.right) > 0) {

            node.right = rightRotate(node.right);

            return leftRotate(node);
        }

        return node;

        }

    void insertElement(int value){
        if(search(root,value)){
            System.out.println(value +"Alreadt Exist!");
            return;
        }
        root = insert(root,value);
        size++;

        System.out.println(value+" inserted.");
    }

    Node insert(Node node , int value){
        if(node == null){
            return new Node(value);
        }

        if( value < node.data){
            node.left = insert(node.left,value);
        }

        else if( value > node.data){
            node.right = insert(node.right,value);
        }
       else {
        return node;
       }

       return rebalance(node);
    }

    boolean searchElement(int value){
        return search(root,value);
    }
    
    boolean search(Node node,int value){
        if(node == null){
            return false;
        }

        if(value == node.data){
            return true;
        }

        if(value < node.data){
            return search(node.left, value);
        }
        else{
            return search(node.right, value);
        }
    }
    void inorder(Node node){
        if(node == null){
            return;
        }

        inorder(node.left);
        System.out.println(node.data +" ");
        inorder(node.right);
    }

    Node findMin(Node node){

        while(node.left !=null){
            node = node.left;
        }
        return  node;
    }

    int findmax(Node node){
        while(node.right!=null){
            node = node.right;
        }

        return node.data;
    }


    void delete(int value){
        root = deletElement(root,value);
        size--;
    }
    Node deletElement(Node node,int value){

        if(node == null){
            return null;
        }

        if(value <node.data){
            node.left = deletElement(node.left,value);
        }
        else if(value > node.data){
            node.right = deletElement(node.right,value);
        }

        else{

            if(root.left == null && root.right == null){
                return null;
            }
            else if(node.left == null){
                return node.right;
            }

            else if(node.right == null){
                return node.left;
            }
            else{
            Node succssor = findMin(node.right);

            node.data = succssor.data;

            node.right = deletElement(node.right,succssor.data); 

        }
        }
        return rebalance(node);
    }

    public static void main(String []args){
        AVLTrees AV = new AVLTrees();
        AV.insertElement(10);
        AV.insertElement(40);
        AV.insertElement(70);
        AV.insertElement(90);
        AV.insertElement(30);
        AV.inorder(AV.root);
        System.out.println(AV.searchElement(20));
        AV.delete(40);
        AV.inorder(AV.root);

        System.out.println("Minimum ="+AV.findMin(AV.root).data);
        System.out.println("Maximum ="+AV.findmax(AV.root));
        
        
    }


}