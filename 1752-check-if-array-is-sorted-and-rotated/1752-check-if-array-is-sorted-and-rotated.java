class Solution {
    public boolean check(int[] nums) {
        boolean flag=false;
        int min=nums[0];
        int rot=-1;
        for(int i=1;i<nums.length;i++){
            if (nums[i]<min){
                min=nums[i];
            }
            if(nums[i]>=nums[i-1]){
                continue;
            }else if(!flag){
                rot=i;
                flag=true;
            }else{
                return false;
            }
        }
        if(!flag){
            return true;
        }else if(nums[rot]==min && nums[nums.length-1]<=nums[0]){
            return true;
        }else{
            return false;
        }
    }
}