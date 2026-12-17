class Solution {

    int[] parent;

    // find the group leader of any node
    public int find(int x) {

        if(parent[x] != x) { // check karo ki node root hai ya nahi
            parent[x] = find(parent[x]);  // paarent ke through root tak jao
        }

        return parent[x];  // root return 
    }

    public int[] findRedundantConnection(int[][] edges) {
        
        int n = edges.length; // to determine the size of parent[]
        parent = new int[n+1];

        // initialize parent array
        for(int i = 1; i <=n; i++) {
            parent[i] = i; // each node have a separate group
        }

        // traverse every edge
        for(int[] edge : edges) {
            // we've to check both endpoints group
            int u = edge[0];
            int v = edge[1];

            // find root of first node and second node
            int rootU = find(u);
            int rootV = find(v);

            // if both roots are same return curr edge
            if(rootU == rootV) {  // check the cycle
                return edge;
            } 

            // if roots are different then connect both
            parent[rootU] = rootV;
        }

        return new int[0];
    }
}