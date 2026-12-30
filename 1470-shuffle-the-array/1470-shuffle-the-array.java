class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr=new int[2*n];
        int i=0;
        while (i<n){
            arr[2*i]=nums[i];
            arr[2*i+1]=nums[i+n];
            i++;
        }return arr;
    }
}