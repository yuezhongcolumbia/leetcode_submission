/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
//     1
//   2   3
// 4  n   5  6

// 1. decide a traversal sequence: post order, in order, pre order
// 2. dealing with null nodes

//  1 2 N N 3 4 N N 5 N N



 



public class Codec {
    private static int idx = 0;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        idx = 0;
        StringBuilder serialized = new StringBuilder();
        serializeDfs(root, serialized);
        return serialized.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> q = new LinkedList<>();
        for(String c: data.split(",")){
            q.add(c);
        }
        return deserializeDfs(q);


    }
    public void serializeDfs(TreeNode root, StringBuilder serialized){
        if (root == null){
            serialized.append('N');
            serialized.append(',');
            return;
        }
        serialized.append(String.valueOf(root.val));
        serialized.append(',');
        serializeDfs(root.left, serialized);
        serializeDfs(root.right, serialized);
    }
    public TreeNode deserializeDfs(Queue<String> q){
        if (q.isEmpty()){
            return null;
        }
        String c = q.poll();
        if (c.equals("N")){
            return null;
        }
        TreeNode res = new TreeNode(Integer.valueOf(c));
        res.left = deserializeDfs(q);
        res.right = deserializeDfs(q);
        return res;
    }
    
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));