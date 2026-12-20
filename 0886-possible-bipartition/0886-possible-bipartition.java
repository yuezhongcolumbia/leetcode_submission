class Solution {
    Map<Integer, List<Integer>> graph;
    int n;
    int[] color;
    public boolean possibleBipartition(int n, int[][] dislikes) {
        this.graph = new HashMap<>();
        this.n = n;
        this.color = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            graph.put(i, new ArrayList<>());
        }

        // 2. construct undirected graph
        for (int[] dislike : dislikes) {
            int a = dislike[0];
            int b = dislike[1];

            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        for(int i = 1; i <= n; i++){
            if (color[i] == 0){
                if (!dfs(i, 1)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(int node, int curColor){
        if (color[node] != 0){
            return color[node] == curColor;
        }
        color[node] = curColor;
        for(int neighbor: graph.get(node)){
            if (!dfs(neighbor, -curColor)){
                return false;
            }
        }
        return true;
    }
}