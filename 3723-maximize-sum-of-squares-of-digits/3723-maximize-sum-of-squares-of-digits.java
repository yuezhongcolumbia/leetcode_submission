class Solution {
    public String maxSumOfSquares(int num, int sum) {
        int remainSum = sum;
        StringBuilder res = new StringBuilder();
        for(int i = 0; i < num; i++){
            int cur = Math.min(9, remainSum);
            res.append(String.valueOf(cur));
            remainSum -= cur;
        }
        if (remainSum != 0) return "";
        return res.toString();
    }
}