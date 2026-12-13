class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int sum=0;
        for(int i=0;i<nums.length;i++){
if(nums[i]==0){
    if(count>sum){
    
    sum=count;
    count=0;
}
else{
    count=0;
}
}
else{
    count++;
}
        
        }
        if(sum>count)
        return sum;
        return count;
    }
}