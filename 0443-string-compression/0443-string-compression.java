class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int idx = 0;
        for(int i = 0; i < n; i++){
         char ch = chars[i];
         int cnt = 0;
         while(i < n && chars[i] == ch){
            cnt++;
            i++;
         }
         if(cnt == 1){
            chars[idx++] = ch;
         }
         else{
            chars[idx++] = ch;
            String s = String.valueOf(cnt);
            for(char dg : s.toCharArray()){
                chars[idx++] = dg;
            }
         }
         i--;
        }
        return idx;
    }
}