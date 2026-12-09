class Solution {
    public int myAtoi(String s) {
        int i=0;
        int n =s.length();
        while(i<n && s.charAt(i)==' '){
            i++;
        }
         
       
        int k=1;
        int sign =0;
        while(i<n && s.charAt(i)=='-'){
            k=-1;
            i++;
            sign+=1;

        }
        
        while(i<n&&s.charAt(i)=='+'){
            i++;
            sign+=1;
        }
        if (sign ==2){
            return 0;
        }
        long res =0;

        while(i<n&&Character.isDigit(s.charAt(i)) ){
            res=res*10+(s.charAt(i)-'0');

            if((res*k)>Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
                
            }
            if((res*k)<Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int )(res*k);
        
    }
}