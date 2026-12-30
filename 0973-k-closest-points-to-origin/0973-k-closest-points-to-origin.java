class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int arr[]=new int[points.length];
        int res[][]=new int[k][2];
int dist=0;
        for(int i=0;i<points.length;i++){
            dist=0;
            for(int j=0;j<2;j++){
                dist=dist+((points[i][j] * points[i][j]));
            }
            arr[i]=(dist);
        }

    int max=0;
    int z=0;
    int l=0;
    while(k!=0){
                    max=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){

            if(max>=arr[i] && arr[i]!=-1){
                max=arr[i];
                l=i;
            }
        }
        arr[l]=-1;
res[z][0]=points[l][0];
res[z][1]=points[l][1];
z++;
k--;


    }
    return res;    
    }
}