/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
  
    Map<TreeNode, TreeNode> parentMap;
    TreeNode startNode;
    public int amountOfTime(TreeNode root, int start) {
        parentMap = new HashMap<>();
        dfs(null, root, start);
        Set<TreeNode> visit = new HashSet<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(startNode);
        visit.add(startNode);
        int step = 0;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                TreeNode cur = q.poll();
                for(TreeNode next: Arrays.asList(cur.left, cur.right, parentMap.get(cur))){
                    if (next != null && !visit.contains(next)){
                        q.add(next);
                        visit.add(next);
                    }
                }
            }
            step++;
        }
        return step - 1;
    }
    public void dfs(TreeNode parent, TreeNode root, int start){
        if (root == null) return;
     
        parentMap.put(root, parent);
        if (root.val == start){
            startNode = root;
        }
        dfs(root, root.left, start);
        dfs(root,root.right, start);
    }
}