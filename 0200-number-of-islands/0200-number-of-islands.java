class Solution {
    int rows;
    int cols;
    char[][] grid;
    boolean[][] visit;
    int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
    
    public int numIslands(char[][] grid) {
        rows = grid.length;
        cols = grid[0].length;
        this.grid = grid;
        visit = new boolean[rows][cols];
        int count = 0;
        for(int r = 0; r < rows; r++){
            for(int c = 0 ; c < cols; c++){
                if (grid[r][c] == '1'){
                   dfs(r,c); 
                   count++;
                }
                
            }
        }
        return count;
    }
    public void dfs(int r, int c){
        visit[r][c] = true;
        grid[r][c] = '0';
        for(int[] dir: dirs){
            int nr = r + dir[0];
            int nc = c + dir[1];
            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1' && !visit[nr][nc]){
                dfs(nr, nc);
            }
        }
    }

}