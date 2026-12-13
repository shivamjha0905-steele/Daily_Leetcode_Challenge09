class Solution {
    public int maxDepth(String s) {
        int depth = 0;
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '('){
                st.push(c);
            }
            if(c == ')'){
                st.pop();
            }
            depth = Math.max(depth, st.size());
        }
        return depth;
    }
}