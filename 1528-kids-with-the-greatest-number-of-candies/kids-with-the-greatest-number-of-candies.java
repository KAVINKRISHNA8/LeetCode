class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
                      List<Boolean>li=new ArrayList<>();
        int m = 0;
        for(int i :candies){
            m=Math.max(m,i);
        }

        for(int i :candies){
            if(i+extraCandies>=m){
                li.add(true);
            }
            else{
                li.add(false);
            }
        }
        return li;
        
    }
}