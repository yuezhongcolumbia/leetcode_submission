class Solution {
    public int characterReplacement(String s, int k) {
       int[] freq = new int[26];
       int maxFreq = 0;
       int left = 0;
       int res = 0;
       
       for(int i = 0; i < s.length(); i++){
        char c = s.charAt(i);
        freq[c - 'A']++;
        maxFreq = Math.max(maxFreq, freq[c - 'A']);
        int flip = i - left + 1 - maxFreq;
        boolean valid = (flip <= k) ? true : false;
        if (valid){
            res = Math.max(res, i - left + 1);
        } else {
             char charLeft  = s.charAt(left);
            freq[charLeft - 'A']--;
            left++;
        }
       }
       return res;
    }
}