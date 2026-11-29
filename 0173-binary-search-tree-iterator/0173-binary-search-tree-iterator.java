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
class BSTIterator {

    // Stack to store nodes in sorted (in-order) manner
    private Stack<TreeNode> s = new Stack<>();

    /* HELPER FUNCTION */
    // push current node and all its left children into stack
    private void storeLeftNodes(TreeNode root) {
        while(root != null) {
            s.push(root);

            root = root.left;
        }
    }

    public BSTIterator(TreeNode root) {

        /* Store all left Most Node */
        storeLeftNodes(root);
    }
    
    // Return the next smallest element and process its right subtree
    public int next() {
        TreeNode ans = s.pop(); // Get the smallest node from top

        // If right child exists, push all its left nodes to stack
        if(ans.right != null ){
            storeLeftNodes(ans.right);
        }

        return ans.val;
    }

    public boolean hasNext() {
        return s.size() > 0;
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */