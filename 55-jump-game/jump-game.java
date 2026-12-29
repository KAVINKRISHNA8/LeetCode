class Solution {
    public boolean canJump(int[] nums) {
        int step=0;
        int i =0;
        while(i<nums.length&&i<=step){
            if(i+nums[i]>step){
                step = i+nums[i];
            }
            if(step>=nums.length-1)
            return true;
            i++;
           

        }
        return nums.length<=1;
    }
}