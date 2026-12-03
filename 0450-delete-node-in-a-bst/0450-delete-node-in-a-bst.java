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

// TC = O(H)
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {

        if (root == null) {
            return null;
        }

        /* CASE I - Search the Node which I want to delete */
        if (root.val < key) {
            root.right = deleteNode(root.right, key);
        } else if (root.val > key) {
            root.left = deleteNode(root.left, key);
        } else {
            /* VOILA CASE root.val == key */

            /* CASE I - Leaf Node */
            if (root.left == null && root.right == null) {
                return null;
            }

            /* CASE II - Single Child */
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            /* CASE III - Two Children  */

            // STEP 1 - Find Inorder Successor (IS)
            TreeNode IS = inorderSuccessor(root.right);

            // Replace current node's value with Inorder Successor, then delete the duplicate IS from right subtree
            root.val = IS.val;

            root.right = deleteNode(root.right, IS.val);
        }

        return root;
    }

    public TreeNode inorderSuccessor(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }

        return root;
    }
}