class Solution {
    public int firstUniqChar(String s) {
      int n = s.length();
        int ans = -1;
        Map<Character, Integer> res = new HashMap<>();
        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            if(res.containsKey(c)){
                res.put(c, res.get(c)+1);
            }
            else{
                res.put(c, 1);
            }
        }
        for(int i = 0; i < n; i++){
        if(res.get(s.charAt(i)) == 1){
            ans = i;
            break;
        }
        }
        return ans;
    }
}