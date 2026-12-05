class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int cnt = 0;
        String vowels = "aeiou";
        for(int i = 0; i < k; i++){
            char c = s.charAt(i);
            if(vowels.indexOf(c) != -1){
                cnt++;
            }
        }
        int max = cnt;
        for(int i = k; i < n; i++){
            char old = s.charAt(i - k);
            char ne = s.charAt(i);
            if(vowels.indexOf(old) != -1){
                cnt--;
            }
            if(vowels.indexOf(ne) != -1){
                cnt++;
            }
            max = Math.max(max, cnt);
        }
        return max;
    }
}