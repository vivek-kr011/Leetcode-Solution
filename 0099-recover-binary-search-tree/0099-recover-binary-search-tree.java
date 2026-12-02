/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    TreeNode prev = null;
    TreeNode first = null;
    TreeNode sec = null;

    public void recoverTree(TreeNode root) {
        
        // Step 1  inorder => find first and second(sec) node
        // Step 2 swap first and sec
        
        inorder(root); 

        // swap
        int temp = first.val;
        first.val = sec.val;
        sec.val = temp;
    }

    public void inorder(TreeNode root) {

        if(root == null){
            return;
        }

        // call for left subtree
        inorder(root.left);

        // check for curr root
        if(prev != null && prev.val > root.val) {
            // we found anomaly
            if(first == null) {
                first = prev;
            }

            sec = root;
        }

        prev = root;

        inorder(root.right);
    }
}