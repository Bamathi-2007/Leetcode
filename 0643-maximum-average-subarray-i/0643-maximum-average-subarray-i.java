class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int currentSum = 0;

        for(int i=0; i<k; i++){
            currentSum += nums[i];
        }

        double maxSum = currentSum;

        for(int i=k; i<nums.length; i++){
            currentSum += nums[i];
            currentSum -= nums[i - k];
            maxSum = Math.max(currentSum, maxSum);
        }

        return maxSum/k;
    }
}