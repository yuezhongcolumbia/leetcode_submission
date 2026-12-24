class Solution {
    Set<Integer> cols;
    Set<Integer> diagsLeft;
    Set<Integer> diagsRight;
    int n;
    int res;
    public int totalNQueens(int n) {
        cols = new HashSet<>();
        diagsLeft = new HashSet<>();
        diagsRight = new HashSet<>();
        this.n = n;
        this.res = 0;
        backtrack(0);
        return res;
    }
    public void backtrack(int r){
        if (r == n) {
            res++;
            return;
        }
        for(int i = 0; i < n; i++){
            if (!cols.contains(i)
                && !diagsLeft.contains(r - i)
                && !diagsRight.contains(r + i) ){
                cols.add(i);
                diagsLeft.add(r - i);
                diagsRight.add(r + i);
                backtrack(r + 1);
                cols.remove(i);
                diagsLeft.remove(r - i);
                diagsRight.remove(r + i);
            }
        }
    }
    
}