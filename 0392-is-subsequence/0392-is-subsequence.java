class Solution {
    public boolean isSubsequence(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();

        int i = 0;
        int j = 0;
        int count = 0;

        while(i < n2 && j < n1){
            if(t.charAt(i) == s.charAt(j)){
                i++;
                j++;
                count++;
            }
            else{
                i++;
            }
        }

        if(count == n1){
            return true;
        }
            return false;
        
    }
}