class Solution {
    public String convertToTitle(int columnNumber) {
        int n = columnNumber;
        StringBuilder ans = new StringBuilder();

        

        while(n != 0){
            n--;

            int rem = n % 26;
            ans.append((char)('A' + rem));
            n/= 26;
            
        }

        return ans.reverse().toString();
    }
}