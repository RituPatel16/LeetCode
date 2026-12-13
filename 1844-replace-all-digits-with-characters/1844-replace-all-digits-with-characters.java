class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for(int i = 0; i < sb.length(); i++){
            if(Character.isDigit(sb.charAt(i))){
                int shift = sb.charAt(i) - '0';
                char newChar = (char)(sb.charAt(i-1) + shift);
                sb.setCharAt(i, newChar);
            }
        }

        return sb.toString();
    }
}