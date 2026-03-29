import java.util.*;
public  class Tree_build{
   public static class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        this.left = null;
        this.right= null;
    }
   }
   static class BinaryTree{
    static int idx=-1;
    public static Node buildetree(int nodes[])
    {
        idx++;
        if(nodes[idx]==-1){
            return null;
        }

        Node  newnode = new Node(nodes[idx]);
        newnode.left=buildetree(nodes);
        newnode.right = buildetree(nodes);

        return newnode;
    }
   }
    public static void main(String[] args)
    {
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree bt = new BinaryTree();
        Node root = bt.buildetree(nodes);
       System.out.println(root.data);
    }
}