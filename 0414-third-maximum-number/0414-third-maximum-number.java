class Solution {
    public int thirdMax(int[] nums) {
        long first=Long.MIN_VALUE;
        long sec=Long.MIN_VALUE;
        long third=Long.MIN_VALUE;
        int count=0;
        for (int i=0;i<nums.length;i++){
            if (nums[i]>first){
                third=sec;
                sec=first;
                first=nums[i];
                count+=1;

            }else if (nums[i]<first && nums[i]>sec){
                third=sec;
                sec=nums[i];
                count+=1;
            }else if (nums[i]>third && nums[i]<sec){
                third=nums[i];
                count+=1;
            }
        }if (count>=3){
            return (int) third;
        }else{
            return (int) first;
        }
    }
}