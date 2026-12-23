class Solution {
    public int romanToInt(String s) {
     int sum=0;
     int flag=1;
int i=0;
     while(i<s.length()){
        if(s.charAt(i)=='I'){
            if(i+1<s.length()){
                if(s.charAt(i+1)=='V'){
                    sum=sum+4;
                    flag=0;
                   
                }
                else if(s.charAt(i+1)=='X'){
                    sum=sum+9;
                    flag=0;
                  
                }
                else{
                    sum+=1;
                }
            }
            else{
                sum+=1;
            }
        }
        if(s.charAt(i)=='V'){
            sum+=5;
        }
        if(s.charAt(i)=='X'){
            if(i+1<s.length()){
                if(s.charAt(i+1)=='L'){
                    sum+=40;
                    flag=0;
                  
                }
                else if(s.charAt(i+1)=='C'){
                    sum+=90;
                    flag=0;
                  
                }
                else{
                    sum+=10;
                }
            }
            else{
                sum+=10;
            }
        }

        if(s.charAt(i)=='L'){
            sum+=50;
        }
        if(s.charAt(i)=='C'){
            if(i+1<s.length()){
                if(s.charAt(i+1)=='D'){
                    sum+=400;
                    flag=0;
                   
                }
                else if(s.charAt(i+1)=='M'){
                    sum+=900;
                    flag=0;
                    
                }
                else {
                    sum+=100;
                }
            }
            else{
                sum+=100;
            }
        }

        if(s.charAt(i)=='D'){
            sum+=500;
       
        }
        if(s.charAt(i)=='M'){
            sum+=1000;
            
        }
        if(flag==1){
            i++;
        }
        if(flag==0){
        flag=1;
        i=i+2;
        }

     }
     return sum;   
    }
}