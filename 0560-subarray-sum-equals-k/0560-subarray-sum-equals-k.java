class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int count = 0;
        int n = nums.length;
        int low = 0;
        while(low < n){
            int sum = 0;
            for(int i = low; i < n; i++){
                sum += nums[i];
                if(sum == k){
                    count++; 
                }
            }
            low++;
        }
        return count;
    }
}