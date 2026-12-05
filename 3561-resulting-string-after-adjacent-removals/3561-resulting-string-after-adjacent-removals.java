class Solution {
    public String resultingString(String s) {

        StringBuilder sb = new StringBuilder(s);
        int i = 0;

        while (i < sb.length() - 1) {

            char a = sb.charAt(i);
            char b = sb.charAt(i + 1);

            if (Math.abs(a - b) == 1 ||
                    (a == 'a' && b == 'z') ||
                    (a == 'z' && b == 'a')) {

                sb.delete(i, i + 2);

                if (i > 0) {
                    i--;
                }
            } else {
                i++;
            }
        }

        return sb.toString();
    }
}