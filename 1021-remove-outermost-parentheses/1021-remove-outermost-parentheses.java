class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder str=new StringBuilder();
        Deque<Character> q=new ArrayDeque<>();
       for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        if(c==')'){
            q.pop();
        }
        if(!q.isEmpty()){
            str.append(c);
        }
        if(c=='('){
            q.push(c);
        }
       }
       return str.toString();
    }
}