class Solution {
    public String frequencySort(String s) {
   int arr[]=new int[129];

   for(int i=0;i<s.length();i++){
    
        arr[(s.charAt(i))]++;
    
   }

StringBuilder sb=new StringBuilder(s.length());

int max=0;
int flag=0;
int k=0;
do{
    max=0;
    flag=0;
    for(int i=0;i<arr.length;i++){
        if(max<arr[i]){
            max=arr[i];
            k=i;
            flag=1;
        }
    }
    while(arr[k]!=0){
        sb.append((char)(k));
       
       arr[k]--;
    }
    
}while(max!=0 && flag==1);
String y=sb.toString();
return y;
    
    }
}