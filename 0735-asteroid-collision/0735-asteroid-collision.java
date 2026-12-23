class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        int n = asteroids.length;
        int[] ans = new int[n];

        int top = -1;

        for (int a : asteroids) {

            boolean alive = true;

            while (alive && a < 0 && top >= 0 && ans[top] > 0) {

                if (ans[top] < -a) {
                    top--;
                }
                else if (ans[top] == -a) {
                    top--;
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                ans[++top] = a;
            }
        }

        return java.util.Arrays.copyOf(ans, top + 1);
    }
}