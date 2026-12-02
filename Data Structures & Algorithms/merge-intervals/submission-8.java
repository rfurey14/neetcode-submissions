class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length == 0){
            return intervals;
        }
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> ans = new ArrayList<>();
        int n = intervals.length;
        int i = 1; 
        int[] currInterval = intervals[0];
        while(i < n){
            if(currInterval[1] >= intervals[i][0]){
                //the next interval starts before the current one ends
                currInterval[0] = Math.min(currInterval[0], intervals[i][0]);
                currInterval[1] = Math.max(currInterval[1], intervals[i][1]);
                i++;
            }else{
                ans.add(currInterval);
                currInterval = intervals[i];
                i++;
            }
        }
        ans.add(currInterval);
        return ans.toArray(new int[ans.size()][]);

        }
        }