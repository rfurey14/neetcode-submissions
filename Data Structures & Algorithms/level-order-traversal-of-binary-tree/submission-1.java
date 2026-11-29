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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Queue<Pair<TreeNode, Integer>> queue = new LinkedList<>();
        if(root == null){
            return ans;
        }
        queue.add(new Pair<>(root, 0));
        int currentLevel = 0;
        List<Integer> currLevelList = new ArrayList<>();

        while(!queue.isEmpty()){
            Pair<TreeNode, Integer> curr = queue.poll();
            TreeNode currNode = curr.getKey();
            int parentLevel = curr.getValue();
            
            if (parentLevel == currentLevel){
                //this is on the current level, add it iinto the list
               
                currLevelList.add(currNode.val);
            }else{
                //if the currNode is not on the same level, then that means we reached a new level
                ans.add(currLevelList);
                currLevelList = new ArrayList<>();
                currLevelList.add(currNode.val);
                currentLevel++;
            }
            
            //add the left child to the queue if it exists
            if(currNode.left != null){
                Pair<TreeNode, Integer> leftChild = new Pair<>(currNode.left, parentLevel + 1);
                queue.add(leftChild);
            }
            //add the right child to the queue if it exists
            if(currNode.right != null){
                Pair<TreeNode, Integer> rightChild = new Pair<>(currNode.right, parentLevel + 1);
                queue.add(rightChild);
            }
        }
        ans.add(currLevelList);
        return ans; 
    }
}
