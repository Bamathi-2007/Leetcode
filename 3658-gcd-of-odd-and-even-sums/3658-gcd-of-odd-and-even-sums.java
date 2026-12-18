class Solution {
    public int gcdOfOddEvenSums(int n) {
        int a = n*n;
        int b = a + n;
        int gcd = gcd(a, b);

        return gcd;
    }

    public int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}