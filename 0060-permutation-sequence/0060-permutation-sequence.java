class Solution {
    StringBuilder sb;
    boolean[] used;
    int count;
    int n;
    int k;

    public String getPermutation(int n, int k) {
        this.n = n;
        this.k = k;
        sb = new StringBuilder();
        used = new boolean[n + 1];
        count = 0;
        backtrack(0);
        return sb.toString();
    }
    public boolean backtrack(int i){
        if (i == n){
            count++;
            if (count == k){
                return true;
            }
        }
        for(int j = 1; j <= n; j++){
            if (used[j]) continue;
            used[j] = true;
            sb.append((char)(j + '0'));
            if (backtrack(i + 1)){
                return true;
            }
            used[j] = false;
            sb.deleteCharAt(sb.length() - 1);
        }
        return false;
        
    }
}