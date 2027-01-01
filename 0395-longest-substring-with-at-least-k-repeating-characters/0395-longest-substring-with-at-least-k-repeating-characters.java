
import java.util.*;

class Solution {
    public int longestSubstring(String s, int k) {

        int maxlen = 0;

        for (int target = 1; target <= 26; target++) {
            HashMap<Character, Integer> map = new HashMap<>();
            int l = 0;
            int r = 0;
            int unique = 0;
            int countAtLeastK = 0;
            while(r < s.length()) {

                if (unique <= target) {

                    char ch = s.charAt(r);

                    map.put(ch, map.getOrDefault(ch, 0) + 1);

                    if (map.get(ch) == 1) {
                        unique++;
                    }

                    if (map.get(ch) == k) {
                        countAtLeastK++;
                    }

                    r++;
                }

                else {

                    char ch = s.charAt(l);

                    if (map.get(ch) == k) {
                        countAtLeastK--;
                    }

                    map.put(ch, map.get(ch) - 1);

                    if (map.get(ch) == 0) {
                        unique--;
                        map.remove(ch);
                    }

                    l++;
                }
                if (unique == target && unique == countAtLeastK) {
                    maxlen = Math.max(maxlen, r - l);
                }
            }
        }
        return maxlen;
    }
}
