class Solution {
    char[][] board;
    String word;
    int rows;
    int cols;
    boolean[][] visit;
    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.word = word;
        rows = board.length;
        cols = board[0].length;
        visit = new boolean[rows][cols];
        for(int r = 0; r < rows; r++){
            for(int c = 0;  c < cols; c++){
                if (dfs(r,c,0)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean dfs(int r, int c, int i){
        if (r < 0 || r >= rows || c < 0 || c >= cols || visit[r][c]){
            return false;
        }
        if (board[r][c] != word.charAt(i)){
            return false;
        }
        if (i == word.length() - 1) return true;
        visit[r][c] = true;
        if ( dfs(r + 1, c, i + 1)
    || dfs(r - 1, c, i + 1)
    || dfs(r, c + 1, i + 1)
    || dfs(r, c - 1, i + 1)){
        return true;
    }
        visit[r][c] = false;
        return false;
    }
}