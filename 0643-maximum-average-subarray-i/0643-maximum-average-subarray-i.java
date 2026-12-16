class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0,max=0;
        int i=0,j=0;
        for(;j<k;j++){
            sum+=nums[j];
        }
        max=sum;
        for(;j<nums.length;j++){
            sum=sum+nums[j]-nums[i++];
            if(max<sum){
                max=sum;
            }
        }
        return (double) max/k;
    }
}