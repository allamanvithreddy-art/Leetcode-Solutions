class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
int arr[]=new int[k];
        for(int i=0;i<nums.length;i++){
            if(h.containsKey(nums[i])){
                h.put(nums[i],h.get(nums[i])+1);
            }
            else{
                h.put(nums[i],1);
            }
        }
int max=0;
int z=0;
int l=0;
while(k!=0){
max=0;

for(Map.Entry<Integer,Integer> entry:h.entrySet()){
if(max<=entry.getValue()){
    max=entry.getValue();
    l=entry.getKey();
}
}
h.put(l,0);
arr[z]=l;
k--;
z++;
}
return arr;

    }
}