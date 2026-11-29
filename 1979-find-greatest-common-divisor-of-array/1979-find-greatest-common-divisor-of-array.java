class Solution {
    public int findGCD(int[] nums) {
        int n = nums.length;
        int max = 0;
        int min = 1000;
        for(int i = 0; i < n; i++){
         min = Math.min(min, nums[i]);
         max = Math.max(max, nums[i]);
        }
        int gcd = 1;
        for(int i = 1; i <= min; i++){
           if(min % i == 0 && max % i == 0){
            gcd = Math.max(gcd, i);
           }
        }
        return gcd;
    }
}