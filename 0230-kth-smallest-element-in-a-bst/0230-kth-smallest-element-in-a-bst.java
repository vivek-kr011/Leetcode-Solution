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

    public int kthSmallest(TreeNode root, int k) {

        // Nodes ko Inorder traversal ke liye temporarily store karne ke liye Stack use kiye hai
        Stack<TreeNode> s = new Stack<>();

        // Traversal starts from root node
        TreeNode current = root;

        // Abhi tak kitne node vist kiya hai, uska count hai yeah 
        int count = 0;

        // Jab tak current node available hai ya Stack mein pending nodes hain
        while (!s.isEmpty() || current != null) {

            // Current subtree ke leftmost node tak pahunchne ke liye yeah loop use ho raha hai 
            while (current != null) {
                s.push(current);

                // Left subtree mein move karo
                current = current.left;
            }

            // Stack se next smallest node ko pop karke visit karo
            current = s.pop();

            // visited nodes ka count inc. ho raha hai
            count++;

            if (count == k) {
                return current.val;

            }

            // current node le right subtree me jao
            current = current.right;
        }

        
        return -1;
    }

    // TC = O(H+K), worst case = O(n);
    // Space = O(H)
}

