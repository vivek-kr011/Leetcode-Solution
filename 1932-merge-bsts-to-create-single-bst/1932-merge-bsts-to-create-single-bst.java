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

    public TreeNode canMerge(List<TreeNode> trees) {

        // Store all BST roots using their values as keys
        Map<Integer, TreeNode> map = new HashMap<>();

        // Store all leaf node values
        Set<Integer> leaves = new HashSet<>();

        for (TreeNode root : trees) {

            map.put(root.val, root);

            // Collect left leaf value
            if (root.left != null &&
                    root.left.left == null &&
                    root.left.right == null) {

                leaves.add(root.left.val);
            }

            // Collect right leaf value
            if (root.right != null &&
                    root.right.left == null &&
                    root.right.right == null) {

                leaves.add(root.right.val);
            }
        }

        // Find the final root
        TreeNode finalRoot = null;

        for (int rootValue : map.keySet()) {

            // Final root value should not exist in leaves
            if (!leaves.contains(rootValue)) {

                finalRoot = map.get(rootValue);
                break;
            }
        }

        // No valid final root found
        if (finalRoot == null) {
            return null;
        }

        // Remove final root because it is already selected
        map.remove(finalRoot.val);

        // Merge all BSTs using DFS
        finalRoot = dfs(finalRoot, map);

        // Check whether all trees have been merged
        if (!map.isEmpty()) {
            return null;
        }

        // Validate the merged BST
        if (!isValidBST(finalRoot, Long.MIN_VALUE, Long.MAX_VALUE)) {
            return null;
        }

        return finalRoot;
    }

    private TreeNode dfs(TreeNode root, Map<Integer, TreeNode> map) {

        // Base case
        if (root == null) {
            return null;
        }

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {

            // Check whether a matching BST root exists
            if (map.containsKey(root.val)) {

                // Replace leaf with the matching BST
                root = map.get(root.val);

                // Remove the tree because it is now merged
                map.remove(root.val);
            }
        }

        // Recursively merge left and right subtrees
        root.left = dfs(root.left, map);
        root.right = dfs(root.right, map);

        return root;
    }

    private boolean isValidBST(TreeNode root, long min, long max) {

        // Empty subtree is a valid BST
        if (root == null) {
            return true;
        }

        // Check whether current value violates the allowed range
        if (root.val <= min || root.val >= max) {
            return false;
        }

        // Validate left subtree
        boolean leftValid = isValidBST(root.left, min, root.val);

        // Validate right subtree
        boolean rightValid = isValidBST(root.right, root.val, max);

        return leftValid && rightValid;
    }
}
