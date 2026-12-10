class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        
        /* Convert edges into Adjaceny List */
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean vis[] = new boolean[n];

        return hasPath(adj, source, destination, vis);
        
    }

    public boolean hasPath(ArrayList<ArrayList<Integer>> adj, int source, int destination, boolean[] vis) {


        if(source == destination) {
            return true;
        }

        vis[source] = true;

        for(int i = 0; i < adj.get(source).size(); i++){

            int neighbour = adj.get(source).get(i);

            if(!vis[neighbour] && hasPath(adj, neighbour, destination, vis)) {
                return true;
            }
        }

        return false;
    }
}