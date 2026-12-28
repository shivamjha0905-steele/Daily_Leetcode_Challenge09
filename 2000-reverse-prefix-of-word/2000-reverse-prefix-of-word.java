class Solution {
    public String reversePrefix(String word, char ch) {
       int n = word.length();
       int cnt = 0;
       if(word.indexOf(ch) == -1){
        return word;
       }
       StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
        if(word.charAt(i) != ch){
            cnt++;
        }
        else{
            break;
        }
        }
       for(int i = cnt; i >= 0; i--){
        sb.append(word.charAt(i));
       }
       for(int i = cnt+1; i < n; i++){
        sb.append(word.charAt(i));
       }
       return sb.toString();
    }
}