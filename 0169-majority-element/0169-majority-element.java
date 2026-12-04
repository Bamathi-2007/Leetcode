class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int temp = 0;

        for(int num : nums){
            if(count == 0){
                temp = num;
            }

            if(num == temp){
                count += 1;
            }
            else{
                count -= 1;
            }
        }

        return temp;
    }
}