class Solution {
    public int numJewelsInStones(String jewels, String stones) {
     int count=0;
     Set<Character>unique=new HashSet<>();   
     for(char c: jewels.toCharArray()){
        unique.add(c);
     }
     for(char c:stones.toCharArray()){
        if(unique.contains(c)){
            count++;
        }
     }
    return count;
    }
}