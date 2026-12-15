class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int k[]=new int[2];

int l=0;
    int count=0;
    int sum=0;
    for(int i=0;i<mat.length;i++){
        for(int j=0;j<mat[0].length;j++){
            if(mat[i][j]==1){
                count++;
            }
        }
        if(count>sum){
            l=i;
            sum=count;
            count=0;
        }
        count=0;
    }

    k[0]=l;
    k[1]=sum;
    return k;
    }
}