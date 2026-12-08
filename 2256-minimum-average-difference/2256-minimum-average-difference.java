class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long minDiff = Long.MAX_VALUE;
        int idx = 0;

        long totalSum = 0;

        for(int i = 0; i < n; i++){
            totalSum += nums[i];
        }

        long leftSum = 0;

        for(int i = 0 ; i < n; i++){
                        
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);


            long rightSum = totalSum - leftSum;

            long rightAvg = 0;

            if(i != n - 1){
                rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff){
                minDiff = Math.min(minDiff, diff);
                idx = i;
            }

            

            
        }

        return idx;
    }
}