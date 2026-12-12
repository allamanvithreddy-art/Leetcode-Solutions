class Solution {
    public void moveZeroes(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                count++;
            }
        }

        int j=0;
        int i=0;
        while(i!=nums.length){
            if(nums[i]!=0){
                nums[j]=nums[i];
                j++;
            }
           
            i++;
        }

        while(count>0){
            nums[j]=0;
            j++;
            count--;
        }
    }
}