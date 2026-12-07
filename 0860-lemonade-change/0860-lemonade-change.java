class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;

        for (int i = 0; i < bills.length; i++) {

            if (bills[i] == 5) {
                five++;
            } else if (bills[i] == 10) {
                ten++;
                if (five < 1) {
                    return false;
                }
                five--;
            } else if (bills[i] == 20) {
                if (ten < 1) {
                    if (five < 3) {
                        return false;
                    }
                    five -= 3;
                }
                else if(five < 1){
                    return false;
                } 
                else {
                    ten--;
                    five--;
                }

            }

        }


        return true;
    }
}