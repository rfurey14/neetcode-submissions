class KthLargest {
    private int k;
    private PriorityQueue<Integer> nums = new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {
        this.k = k; 
        for(int i = 0; i < nums.length; i++){
            this.nums.add(nums[i]); 

            if(this.nums.size() > k){
                this.nums.poll(); //only keep the k largest 
            }
        }
        
    }
    
    public int add(int val) {
        this.nums.add(val);
        if(this.nums.size() > k){
            this.nums.poll();
        }
        return this.nums.peek();
        
    }
}
