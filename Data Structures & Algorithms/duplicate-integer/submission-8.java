class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Boolean> exists = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(exists.containsKey(nums[i])){
                return true;
            }
            exists.put(nums[i], true);

        }
        return false;
        
    }
}