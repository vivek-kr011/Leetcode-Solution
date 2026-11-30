/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {

        if(root == null || root.left == null){
            return root;
        }

        Queue<Node> q = new LinkedList<>();
        /* Add root node and null in queue */
        q.add(root);
        q.add(null);

        Node prev = null; // previous node ko track karne ke liye pointer initialze kiye hai 

        /* Level Order Traversal */
        while(!q.isEmpty()) {
            Node currNode = q.remove();
            
            /* 2 condition is exist - ya to q se valid value remove karenge ya to nulll value */
            if(currNode == null) {

                /* Case 1 = Queue completely empty */
                if(q.isEmpty()) {
                    break;
                } 

                /* Case 2 - next level ka end mark karne ke liye dobara null add kar denge  */
                q.add(null);

            } else {  // currNode is not null

                /* currNode ke left and right check */
                if(currNode.left != null) {
                    q.add(currNode.left);
                }

                if(currNode.right != null){
                    q.add(currNode.right);
                }

                /* Check for prev */
                if(prev != null){
                    prev.next = currNode;
                }
            }

            prev = currNode; // dono cases mein update hoga

        }

        return root;
    }
}