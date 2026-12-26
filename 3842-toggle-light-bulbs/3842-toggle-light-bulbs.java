class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        Map<Integer, Integer> res = new HashMap<>();
        for(int num : bulbs){
            if(res.containsKey(num)){
                res.put(num, res.get(num)+1);
            }
            else
                res.put(num, 1);
            
        }
        for(Map.Entry<Integer, Integer> e : res.entrySet()){
            if(e.getValue() % 2 != 0){
                ans.add(e.getKey());
            }
        }
        Collections.sort(ans);
        return ans;
    }
}