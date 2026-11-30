class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;

        int[] ans = new int[n+1];

        ans[0] = 0;
        int idx = 1;

        for(int i = 0; i < n; i++){
            ans[idx] = ans[idx - 1] + gain[i];
            idx++;
        }

        int max = ans[0];

        for(int i = 0; i < n+1; i++){
            if(ans[i] > max){
                max = ans[i];
            }
        }
        return max;
    }
}