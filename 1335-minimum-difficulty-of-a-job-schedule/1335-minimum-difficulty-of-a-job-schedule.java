class Solution {
    int[][] memo;
    int n;
    int[] jobDifficulty;
    int d;
    public int minDifficulty(int[] jobDifficulty, int d) {
        if (d > jobDifficulty.length) return -1;
        n = jobDifficulty.length;
        this.jobDifficulty = jobDifficulty;
        this.d = d;
        memo = new int[n][d + 1];
        for(int i = 0; i < n; i++){
            Arrays.fill(memo[i],-1);
        }
        return dfs(0, d);
    }
    public int dfs(int i, int days){
        if (days == 1){
            int max = -1;
            for(int start = i; start < jobDifficulty.length; start++ ){
                max = Math.max(max, jobDifficulty[start]);
            }
            return memo[i][1] = max;       
        }
        if (memo[i][days] != -1){
            return memo[i][days];
        }
        int res = Integer.MAX_VALUE;
        int max =  jobDifficulty[i];
        for(int start = i; start <= jobDifficulty.length - days; start++){
            max = Math.max(max, jobDifficulty[start]);
            res = Math.min(res, max + dfs(start + 1, days - 1));
        }
        return memo[i][days] = res;
    }
}
