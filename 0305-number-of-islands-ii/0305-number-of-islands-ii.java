class Solution {
    public List<Integer> numIslands2(int m, int n, int[][] positions) {
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int count = 0;
        List<Integer> res = new ArrayList<>();
        DSU dsu = new DSU(m, n);
        int[][] grid = new int[m][n];
        for(int[] position: positions){
            //id
            int r = position[0];
            int c = position[1];
            int id = r * n + c;
            //skip duplicate
            if (grid[r][c] == 1){
                res.add(count);
                continue;
            }
            grid[r][c] = 1;
            count++;
            //neighbor merge
            for(int[] dir: dirs){
                int nr = r + dir[0];
                int nc = c + dir[1];
                //bound check
                 if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }
                int neighborId = nr * n + nc;
                //merge
                if (grid[nr][nc] == 1 && dsu.union(id, neighborId)){
                    count--;
                }
                
            }
            res.add(count);
        }
        return res;
    }

    static class DSU{
        private int[] parent;
        private int[] size;
        public  DSU(int m, int n){
            parent = new int[n * m];
            size = new int[n * m];
            for(int i = 0; i < parent.length; i++){
                parent[i] = i;
            }
            Arrays.fill(size, 1);
        }
        private int find(int x){
            if (parent[x] != x ){
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        public boolean union(int x, int y){
            int parentX = find(x);
            int parentY = find(y);
            if (parentX == parentY){
                return false;
            }
            if (size[parentX] > size[parentY]){
                parent[parentY] = parentX;
                size[parentX] += size[parentY];
            } else {
                parent[parentX] = parentY;
                size[parentY] += size[parentX];
            }
            return true;

        }
    }
}