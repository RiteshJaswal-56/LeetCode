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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null){
            return result;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int levelnum = 0;
        while(!q.isEmpty()){
            int n = q.size();
            ArrayList<Integer> level = new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode curr = q.poll();
                level.add(curr.val);

                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
            if(levelnum % 2 == 1){
                Collections.reverse(level);
            }
            levelnum++;
            result.add(level);
        }
        return result;
    }
}