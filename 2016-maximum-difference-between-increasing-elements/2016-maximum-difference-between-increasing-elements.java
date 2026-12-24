class Solution {
    public int maximumDifference(int[] nums) {
        int dif=-1;
        int min=nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=min){
                min=nums[i];
            }else if(nums[i]-min>dif){
                dif=nums[i]-min;
            }
        }return dif;
    }
}