package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class InvertBT {
    public static void main(String[] args) {

        TreeNode tree = new TreeNode(1);
        tree.right = new TreeNode(3);
        tree.left = new TreeNode(2);
        tree.left.left = new TreeNode(6);
        tree.right.left = new TreeNode(4);
        tree.right.right = new TreeNode(5);

        //  List<Integer> preorderTraversal = preorderTraversal_recursion(tree);
        //levelOrder(tree);
        invertTree(tree);
        System.out.println(tree);



    }
    public static TreeNode invertTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<TreeNode>();
        // Base case: if the tree is empty...
        if(root != null){
            // Push the root node...
            q.add(root);
        }
        // Loop till queue is empty...
        while(!q.isEmpty()){
            // Dequeue front node...
            TreeNode temp = q.poll();
            // Enqueue left child of the popped node...
            if(temp.left != null)
                q.add(temp.left);
            // Enqueue right child of the popped node
            if(temp.right != null)
                q.add(temp.right);
            // Swapping process...
            TreeNode curr = temp.left;
            temp.left = temp.right;
            temp.right = curr;
        }
        return root;
    }
}
