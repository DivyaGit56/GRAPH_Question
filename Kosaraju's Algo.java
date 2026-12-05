class Solution {

    private void dfs1(int node, boolean[] vis,
                      ArrayList<ArrayList<Integer>> adj,
                      Stack<Integer> st) {

        vis[node] = true;

        for (int neighbour : adj.get(node)) {
            if (!vis[neighbour]) {
                dfs1(neighbour, vis, adj, st);
            }
        }

        st.push(node);
    }

    private void dfs2(int node, boolean[] vis,
                      ArrayList<ArrayList<Integer>> rev) {

        vis[node] = true;

        for (int neighbour : rev.get(node)) {
            if (!vis[neighbour]) {
                dfs2(neighbour, vis, rev);
            }
        }
    }

    public int kosaraju(int V,
                        ArrayList<ArrayList<Integer>> adj) {

        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();

        // Step 1: First DFS
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs1(i, vis, adj, st);
            }
        }

        // Step 2: Reverse graph
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            rev.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int neighbour : adj.get(i)) {
                rev.get(neighbour).add(i);
            }
        }

        // Step 3: Second DFS
        Arrays.fill(vis, false);

        int count = 0;

        while (!st.isEmpty()) {

            int node = st.pop();

            if (!vis[node]) {
                count++;
                dfs2(node, vis, rev);
            }
        }

        return count;
    }
}
