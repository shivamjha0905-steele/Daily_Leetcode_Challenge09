class Solution {
    public String makeGood(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            if((st.size() > 0) && (st.peek() == Character.toLowerCase(c) || st.peek() == Character.toUpperCase(c)) && (st.peek() != c)){
                st.pop();
            }
            else{
                st.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char c : st){
            sb.append(c);
        }
        return sb.toString();
    }
}