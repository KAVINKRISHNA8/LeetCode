class Solution {

    
    public int fib(int n) {

    int []k =new int [n+1];
    if (n==0)
    return 0;
    if(n==1)
    return 1;
  else{
   k[0]=0;
    k[1]=1;

    for(int i =2;i<k.length;i++){
        k[i]=k[i-1]+k[i-2];
    }
  }
    return k[n];
  




        
        
    }
}