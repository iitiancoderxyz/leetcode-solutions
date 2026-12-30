class Solution {
    public void nextPermutation(int[] nums) {
        int l=0,r=nums.length-1;
        for(int i=nums.length-1;i>0;i--){
            if(nums[i]>nums[i-1]){
                int idx=nums.length-1;
                while(nums[idx]<=nums[i-1]){
                    idx--;
                }
                int temp=nums[idx];
                nums[idx]=nums[i-1];
                nums[i-1]=temp;
                l=i;
                break;
            }
        }
        while(l<r){
            int temp=nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
    }
}