class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        Map<Character, Integer> res = new HashMap<>();
        for(int i = 0; i < n; i++){
         char c = s.charAt(i);
         if(res.containsKey(c))
         res.put(c, res.get(c)+1);
         else
         res.put(c, 1);
        }
        List<Integer> aa = new ArrayList<>();
       for(Map.Entry<Character, Integer> e : res.entrySet()){
        aa.add(e.getValue());
       }
       int counts[] = new int[aa.size()];
       int idx = 0;
       for(int num : aa){
        counts[idx++] = num;
      } 
    Arrays.sort(counts);
    int d = counts.length - k;
    if(d <= 0) return 0;
    int sum = 0;
    for(int i = 0; i < d; i++){
        sum += counts[i];
    }
    return sum;
    }
}