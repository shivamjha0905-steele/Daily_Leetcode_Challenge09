class Solution {
    public int sumOfUnique(int[] nums) {
        Map<Integer, Integer> res = new HashMap<>();
        int sum = 0;
        for(int num : nums){
           res.put(num, res.getOrDefault(num, 0) + 1);
        }
        for(Map.Entry<Integer, Integer> e : res.entrySet()){
            if(e.getValue() == 1){
                sum += e.getKey();
            }
        }
        return sum;
    }
}