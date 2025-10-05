package learning.intervews;

import java.util.LinkedList;
import java.util.Queue;

 class TreeNode {
     public TreeNode(int val, TreeNode left, TreeNode right) {
         this.val = val;
         this.left = left;
         this.right = null;
     }

    public TreeNode(int val) {
        this.val = val;
    }

    public int val;
    public TreeNode left;
    public TreeNode right;

public class BinartTree{
       public TreeNode root;
       public void inOrder(TreeNode node){
           if(node==null) return;
           inOrder(node.left);
           System.out.print(node.val + " ");
           inOrder(node.right);
       }
    public void preOrder(TreeNode node){
        if(node==null) return;
        System.out.print(node.val + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    public void postOrder(TreeNode node){
        if(node==null) return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.val + " ");
    }
    public void levelOrder(TreeNode root){
        if(root==null) return;
        Queue<TreeNode> treeNodes = new LinkedList<>();
        treeNodes.add(root);
        while (!treeNodes.isEmpty()){
            TreeNode queue = treeNodes.poll();
            System.out.print(queue.val + "");
            if(queue.left!=null){
                treeNodes.add(left);
            }
            if(queue.right!=null){
                treeNodes.add(right);
            }

        }
        //postOrder(node.left);
        //postOrder(node.right);
        //System.out.print(node.val + " ");
    }
    }

    public void main(String[] args) {
        BinartTree binartTree  = new BinartTree();
        binartTree.root = new TreeNode(1);
        binartTree.root.left = new TreeNode(2);
        binartTree.root.right = new TreeNode(3);
        binartTree.root.left.left = new TreeNode(4);
        binartTree.root.right.right = new TreeNode(5);
        System.out.println("inorder to left to right");
        binartTree.inOrder(binartTree.root);
        System.out.println();
        System.out.println("preorder to left to right");
        binartTree.preOrder(binartTree.root);
        System.out.println();
        System.out.println("postorder to left to right");
        binartTree.postOrder(binartTree.root);
        System.out.println();
        binartTree.levelOrder(binartTree.root);
        System.out.println();
    }
}
