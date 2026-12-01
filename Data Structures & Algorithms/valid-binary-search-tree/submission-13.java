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
    public boolean isValidBST(TreeNode root) {
        return validate(root, Integer.MIN_VALUE, Integer.MAX_VALUE);

    }
    public boolean validate(TreeNode curr, int minimum, int maximum){
        if (curr == null){
            return true;
        }
        if(!(minimum < curr.val && curr.val < maximum)){
            return false;
        }
        if(curr.right != null && curr.left == null){
            return validate(curr.right, curr.val, maximum);
        }
        if(curr.left != null && curr.right == null){
            return validate(curr.left, minimum, curr.val);
        }
        if(curr.left != null && curr.right != null){
            return validate(curr.left, minimum, curr.val) && validate(curr.right, curr.val, maximum);
        }
        return true;
    }
}
