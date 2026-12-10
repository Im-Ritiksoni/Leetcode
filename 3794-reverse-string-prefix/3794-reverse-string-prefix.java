class Solution {
    public String reversePrefix(String s, int k) {
       char character[]=s.toCharArray();
       int first_character=0;
       int last_character=k-1;
       while(first_character < last_character){
        char temp=character[last_character];
        character[last_character]=character[first_character];
        character[first_character]=temp;
       first_character++;
        last_character--;
       }
       return new String(character);
    }
}