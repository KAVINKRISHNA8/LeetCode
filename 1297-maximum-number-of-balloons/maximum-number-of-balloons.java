class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character,Integer>mp=new HashMap<>();
        for(char c: text.toCharArray()){
            mp.put(c,(mp.getOrDefault(c,0)+1));

        }
        int max=0;

        
        if( mp.containsKey('a')&&mp.containsKey('b')&&mp.containsKey('n')&&mp.containsKey('l')&&mp.containsKey('o'))
        return Math.min(mp.get('a'),Math.min(mp.get('b'),Math.min((mp.get('l')/2),Math.min((mp.get('o')/2),mp.get('n')))));
        else return 0;

        
    }
}