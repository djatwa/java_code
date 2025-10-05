package learning.binaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {
    public static  class Node{
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
        static class BinaryTress{
            static int idx = -1;
            public static Node buildTree(int node[]){
                idx++;
                if(node[idx]==-1){
                    return null;
                }
                Node newNode = new Node(node[idx]);
                newNode.left=buildTree(node);
                newNode.right = buildTree(node);
                return newNode;
            }

        }
        public static void preOrder(Node root){
            if(root==null){
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
        public static void postOrder(Node root){
            if(root==null){
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }
        public static int countNode(Node rood){
            if(rood==null){
                return 0;
            }
            int leftNode = countNode(rood.left);
            int rightNode = countNode(rood.right);
            return leftNode+rightNode+1;
        }
        public static int sumOfNode(Node rood){
            if(rood==null){
                return 0;
            }
            int sumLeftNode = sumOfNode(rood.left);
            int sumRightNode = sumOfNode(rood.right);
            return sumLeftNode+sumRightNode+rood.data;
        }
        public static void leveOrder(Node root){
            if(root==null){
                return;
            }
            Queue<Node> queue = new LinkedList<>();
            queue.add(root);
            queue.add(null);
            while(!queue.isEmpty()){
                Node currNode = queue.remove();
                if(currNode==null){
                    System.out.println();
                    if(queue.isEmpty()){
                        break;
                    }
                    else {
                        queue.add(null);
                    }
                }
                else {
                    System.out.print(currNode.data + " ");
                    if(currNode.left!= null){
                        queue.add(currNode.left);
                    }
                    if(currNode.right!= null){
                        queue.add(currNode.right);
                    }
                }

            }
        }
        public static int hight(Node root){
            if(root==null){
                return 0;
            }
            int leftHight = hight(root.left);
            int rightHight = hight(root.right);
            int myHight= Math.max(leftHight,rightHight)+1;
            return myHight;
        }
        public static int diameter(Node root){
            if(root==null){
                return 0;
            }
            int leftDia = diameter(root.left);
            int rightDia = diameter(root.right);
            int dia3 = hight(root.left)+hight(root.right)+1;
            return Math.max(dia3,Math.max(leftDia,rightDia));
        }

        public static void main(String[] args) {
            int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
            BinaryTress tress = new BinaryTress();
            Node root = tress.buildTree(nodes);
            //preOrder(root);
            //inorder(root);
            //postOrder(root);
            //leveOrder(root);
            System.out.println(countNode(root));
            System.out.println(sumOfNode(root));
            System.out.println(hight(root));
            System.out.println(diameter(root));
        }
    }

}

