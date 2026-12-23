class Solution {
    public boolean check(int[] nums) {
        int[] dup=nums.clone();
        Arrays.sort(dup);
        if(Arrays.equals(dup,nums)){
            return true;
        }
        int min=dup[0];
        boolean flag=true;
        for (int i=1; i<nums.length;i++){
            if (i>0 && (nums[i] < nums[i-1]) && nums[i]==min && flag){
                flag=false;
                continue;
            }if (nums[i]>=nums[i-1]){
                continue;
            }else{
                return false;
            }
        }
        if(nums[nums.length-1]<=nums[0]){
            return true;
        }else{
            return false;
        }
    }
}