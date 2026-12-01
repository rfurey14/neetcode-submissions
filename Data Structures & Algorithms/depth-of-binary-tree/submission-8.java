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
    public int maxDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        Deque<Pair<TreeNode, Integer>> stack = new LinkedList<>();
        int maxDepth = 1; 
        stack.push(new Pair<>(root, 1));

        while(!stack.isEmpty()){
            Pair<TreeNode, Integer> curr = stack.pop();
            maxDepth = Math.max(curr.getValue(), maxDepth);
            if(curr.getKey().left != null){
                stack.push(new Pair<TreeNode, Integer>(curr.getKey().left, curr.getValue() + 1));
            }
            if(curr.getKey().right != null){
                stack.push(new Pair<TreeNode, Integer> (curr.getKey().right, curr.getValue() + 1));
            }
            

        }
        return maxDepth;
        
    }
}
