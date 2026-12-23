class Solution {
    public List<String> fizzBuzz(int n) {
        ArrayList<String> k=new ArrayList<>();
        for(int i=1;i<=n;i++){
if(i%3==0 && i%5==0){
k.add("FizzBuzz");
}
else if(i%3==0){
    k.add("Fizz");
}
else if(i%5==0){
    k.add("Buzz");
}
else{
    k.add(Integer.toString(i));
}

        }
        return k;
    }
}