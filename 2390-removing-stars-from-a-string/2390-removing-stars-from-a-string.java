class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '*' && st.size() > 0){
                st.pop();
            }
            else if(c != '*'){
                st.push(c);
            }
        }
        StringBuilder res = new StringBuilder();
        for(char c : st){
            res.append(c);
        }
        return res.toString();
    }
}