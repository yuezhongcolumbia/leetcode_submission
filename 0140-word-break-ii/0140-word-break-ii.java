class Solution {
    // 1. according to wordSet(make dict into a set):
    //     if t
    String s;
    Set<String> wordSet;
    StringBuilder path;
    List<String> res;
    public List<String> wordBreak(String s, List<String> wordDict) {
        this.s = s;
        wordSet = new HashSet<>();
        path = new StringBuilder();
        res = new ArrayList<>();
        for(String str: wordDict){
            wordSet.add(str);
        }        
        backtrack(0);
        return res;
    }

    public void backtrack(int idx){
        if (idx == s.length()){
            path.deleteCharAt(path.length() - 1);
            res.add(path.toString());
            return;
        }
        for(int i = idx; i < s.length(); i++){
            String subStr = s.substring(idx, i + 1);
            if (wordSet.contains(subStr)){
                int len = path.length();
                path.append(subStr);
                path.append(" ");
                backtrack(i + 1);
                path.setLength(len);
            }
        }
    }
}