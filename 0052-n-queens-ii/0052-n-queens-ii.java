class Solution {
    boolean[][] board;
    int n;
    int res;
    public int totalNQueens(int n) {
        this.board = new boolean[n][n];
        this.n = n;
        this.res = 0;
        backtrack(0);
        return res;
    }
    public void backtrack(int r){
        if (r == n) {
            res++;
            System.out.println("res:   " + res);
            return;
        }
        boolean isPlaced = false;
        for(int i = 0; i < n; i++){
            if (isValid(r, i)){
                System.out.println("row" + r);
                System.out.println("col" + i);
                board[r][i] = true;
                isPlaced = true;
                backtrack(r + 1);
                board[r][i] = false;
                isPlaced = false;
            }
            if (isPlaced) continue;
        }
    }
    public boolean isValid(int r, int c){
        for(int i = c - 1; i >= 0; i--){
            if (board[r][i]) return false;
        }
        for(int i = r - 1; i >= 0; i--){
            if (board[i][c]) return false;
        }
        int nr = r - 1;
        int nc = c - 1;
        while (nr >= 0 && nc >=0){
            if (board[nr][nc]) return false;
            nr--;
            nc--;
        }
        nr = r - 1;
        nc = c + 1; 
        while (nr >= 0 && nc >= 0 && nc < n){
            if (board[nr][nc]) return false;
            nr--;
            nc++;
        }
        return true;
    }
}