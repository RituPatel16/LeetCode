class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        
        for(int i = 0; i < n; i++){
            long min = nums[i];
            long max = nums[i];

            for(int j = i; j < n; j++){
                long diff = max - min;
                sum += diff;

                if(j + 1 < n && nums[j + 1] > max){
                    max = nums[j + 1];
                }
                if(j + 1 < n && nums[j + 1] < min){
                    min = nums[j + 1];
                }

            }
        }

        return sum;
    }
}