class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length - 1;
        int m = n+2;

        for(int i=n; i>=0; i--){
            if(digits[i] < 9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        int[] ans = new int[m];
        ans[0] = 1;

        return ans;
    }
}