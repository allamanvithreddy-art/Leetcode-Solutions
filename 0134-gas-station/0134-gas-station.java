class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sum=0;
        int max=0;
        int k=-1;
for(int i=0;i<gas.length;i++){
    sum+=(gas[i]-cost[i]);
}
if(sum<0){
    return -1;
}
if(sum>=0){
    for(int i=0;i<gas.length;i++){
        if(max<(gas[i]-cost[i])){
          k=i;
            if(call(gas,cost,k)>=0){
                return k;
            }
            
        }
    }
    return 0;
}
return k;
    }

    public int call(int gas[],int cost[],int k){
int sum1=0;
        int m=k;
        int l=0;
        
    do{
        sum1+=(gas[m]-cost[m]);
        if(sum1<0){
            return -1;
        }
        m=((m+1)%gas.length);
    }while(m!=k);
    return sum1;
    }
}