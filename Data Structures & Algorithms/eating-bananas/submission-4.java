class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int l = 1; 
        int r = piles[piles.length-1];
        int minRate = Integer.MAX_VALUE;
        int k = l +  (r-l) / 2; //this is the current rate

        while(l <= r){
         
          
          

          //calculate how long it takes to eat bananas at this rate
          long hours = calculateRate(piles, k);
          if (hours <= h){
            //the amount of time is less than what was given
            minRate = Math.min(minRate, k);
            //see if we can find a smaller k value
            r = k-1;
            k = l + (r-l)/2;
          }else{
            //the rate didn't beat the hours given, we need to increase the rate
            l = k+1;
            k = l + (r-l) / 2;
          }
        }
      return minRate;
        
    }
    public long calculateRate(int[] piles, int rate){
        long hours = 0; 
        for(int i = 0; i < piles.length; i++){
            hours = hours + Math.ceilDiv(piles[i], rate);
        }
        return hours;
    }
}
