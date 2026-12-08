class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return 0;
        }
       long prefix[] = new long[n];
       long suffix[] = new long[n];
       long sum = 0;
       for(int i = 0; i < n; i++){
        sum += nums[i]; 
       }
       long leftsum = 0;
    for(int i = 0; i < n; i++){
        leftsum += nums[i];
        prefix[i] += leftsum/(i+1);
        if(i == n - 1){
            suffix[i] = 0;
        }
        else{
            suffix[i] = (sum - leftsum)/(n-i-1);
        }

    }
    long mindiff = Long.MAX_VALUE;
    int minIndex = 0;
    for(int i = 0; i < n; i++) {
            long diff = Math.abs(prefix[i] - suffix[i]);
            if(diff < mindiff) {
                mindiff = diff;
                minIndex = i;
            }
        }
    return minIndex;
    }
}