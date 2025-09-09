import java.util.*;

 class GraphCycleDetector {
    private final int V;
    private final List<List<Integer>> adj;

    public GraphCycleDetector(int V, int[][] edges) {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
    }

    private boolean dfs(int node, int parent, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfs(neighbor, node, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                
                return true;
            }
        }
        return false;
    }

    public boolean containsCycle() {
        boolean[] visited = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfs(i, -1, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    
    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0,1}, {1,2}, {2,3}, {3,4}, {4,0}};
        GraphCycleDetector g = new GraphCycleDetector(V, edges);
        System.out.println(g.containsCycle());  
    }
}
