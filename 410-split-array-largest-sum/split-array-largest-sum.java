class Solution {
    public int splitArray(int[] nums, int k) {
        int tc =0;
        int s=0;
        for (int num : nums) {
            s = Math.max(s, num);
            tc += num;
        }
        while (s < tc) {
            int mid = s + (tc - s) / 2;
            int c = 1;
            int kk = 0;

        for (int num : nums) { 
            if (kk + num > mid) {
                c++;
                kk = num;
            } else {
                kk += num;
            }
        }
                    if (c <=k) {
                tc = mid;
            } else {
                s=mid +1;
            }
        }

        return s;
    }






























































































                                                                                          


























        
        
                                                                                                                         
                                                                                                                          
                                                                                                                           
                                                                                                                            
                                                                                                                             
                                                                                                                              
                                                                                                                               
                                                                                                                                
                                                                                                                                 
                                                                                                                                  
                                                                                                                                   
                                                                                                                                    
                                                                                                                                     
                                                                                                                                      
                                                                                                                                       
                                                                                                                                        
                                                                                                                                         
                                                                                                                                          
                                                                                                                                           
                                                                                                                                            
                                                                                                                                             
                                                                                                                                              
                                                                                                                                               
                                                                                                                                                
                                                                                                                                                 

                                                                                                                                                   
                                                                                                                                                    
                                                                                                                                                     
                                                                                                                                                      
    
}