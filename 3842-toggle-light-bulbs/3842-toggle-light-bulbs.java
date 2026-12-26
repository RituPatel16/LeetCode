class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];

        for(int i = 0; i < bulbs.size(); i++){
            freq[bulbs.get(i)] = 0;
        }

        for(int i = 0; i < bulbs.size(); i++){
            if(freq[bulbs.get(i)] == 0){
                freq[bulbs.get(i)] = 1;
            }
            else{
                freq[bulbs.get(i)] = 0;
            }
        }

        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < freq.length; i++){
            if(freq[i] == 1){
                ans.add(i);
            }
        }

        if(ans.size() > 1){
            Collections.sort(ans);
        }

        return ans;

    }
}