class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> visited = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int needed =  target - nums[i];
            if(visited.containsKey(needed)){
                int[] ans = new int[] {visited.get(needed), i};
                return ans;
            }else{
                visited.put(nums[i], i);
            }
        }
        int[] temp = new int[] {};
        return temp;

    }
}
