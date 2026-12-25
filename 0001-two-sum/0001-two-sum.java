class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer, Integer> res = new HashMap<>();
        for(int i = 0; i < n; i++){
            res.put(nums[i], i);
        }
        for(int i = 0; i < n; i++){
            int rem = target - nums[i];
            if(res.containsKey(rem) && res.get(rem) != i){
                return new int[]{res.get(rem), i};
            }
        }
        return new int[]{-1, -1};
    }
}