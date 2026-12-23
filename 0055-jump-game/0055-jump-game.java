class Solution {
    int[] nums;
    Boolean[] memo;

    public boolean canJump(int[] nums) {
        this.nums = nums;
        memo = new Boolean[nums.length];
        return dfs(0);
    }

    private boolean dfs(int idx) {
        if (idx + nums[idx] >= nums.length - 1) {
            return true;
        }

        if (memo[idx] != null) {
            return memo[idx];
        }

        for (int i = nums[idx]; i >= 1; i--) {
            if (dfs(idx + i)) {
                return memo[idx] = true;
            }
        }

        return memo[idx] = false;
    }
}