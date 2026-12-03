class Solution {
    public int reverse(int x) {
        int temp = x;
        x = Math.abs(x);

        long res = Long.parseLong(new StringBuilder(
            String.valueOf(x)).reverse().toString());

        if (temp < 0){
            res *= -1;
        }
        if (res < -(1<<31) || res > (1<<31)-1){
            return 0;
        }
        return (int)res;
    }
}
