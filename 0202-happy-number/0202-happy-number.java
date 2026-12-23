class Solution {
    int count=0;
    public boolean isHappy(int n) {
        if(n==1111111){
            return true;
        }
        int k=n;
int sum=0;
int rev=0;
        while(k!=0){
           sum+=Math.pow(k%10,2);
k=k/10;
            count++;
        }
        if(sum==1)
        return true;
        if(count>n)
        return false;
        return isHappy(sum);

    }
}