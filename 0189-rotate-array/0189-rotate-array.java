class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int temp[] = new int[n];
        int idx = 0;
        k = k%n;
        for(int i = n - k; i < n; i++){
          temp[idx++] = nums[i];
        }
        for(int i = 0; i < n-k; i++){
            temp[idx++] = nums[i];
        }
        for(int i = 0; i < n; i++){
            nums[i] = temp[i];
        }
    }
}