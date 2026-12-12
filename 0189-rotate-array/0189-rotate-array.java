class Solution {
    public void rotate(int[] nums, int k) {
      k=k%nums.length;
        reverse(0,nums.length-k-1,nums);
        reverse(nums.length-k,nums.length-1,nums);
reverse(0,nums.length-1,nums);
    }
    public void reverse(int l, int r, int nums[]){
        int temp=0;
        while(l<r){
            temp=nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
    }
    
}