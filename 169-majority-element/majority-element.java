class Solution {
    public int majorityElement(int[] nums) {
        int candident = 0;
        int count = 0;

        for(int i=0;i<nums.length;i++){
            if(count == 0){
                candident = nums[i];   
            }

            if(nums[i] == candident){
                count++;
            }
            else{
                count--;
            }
        }
        return candident;
    }
}