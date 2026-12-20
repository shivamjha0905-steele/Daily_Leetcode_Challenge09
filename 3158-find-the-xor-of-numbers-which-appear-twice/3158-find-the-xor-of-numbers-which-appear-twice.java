class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int n = nums.length;
       int xor = 0;
       Map<Integer, Integer> res = new HashMap<>();
       for(int i = 0; i < n; i++){
        if(res.containsKey(nums[i])){
            res.put(nums[i], (res.get(nums[i]) + 1));
        }
        else{
            res.put(nums[i], 1);
        }
       }
       for(Map.Entry<Integer, Integer> e : res.entrySet()){
        if(e.getValue() == 2){
            xor ^= e.getKey();
        }
       }
       return xor;
    }
}