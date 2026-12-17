class Solution {

    int[] parent;

    // find the group leader of any node
    public int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public int[] findRedundantConnection(int[][] edges) {
        
        int n = edges.length;
        parent = new int[n+1];

        for(int i = 1; i <=n; i++) {
            parent[i] = i;
        }

        // traverse every edge
        for(int[] edge : edges) {

            // find root of first node and second node
            int u = edge[0];
            int v = edge[1];

            int rootU = find(u);
            int rootV = find(v);

            // if both roots are same return curr edge
            if(rootU == rootV) {
                return edge;
            } 

            // else connect both
            parent[rootU] = rootV;
        }

        return new int[0];
    }
}