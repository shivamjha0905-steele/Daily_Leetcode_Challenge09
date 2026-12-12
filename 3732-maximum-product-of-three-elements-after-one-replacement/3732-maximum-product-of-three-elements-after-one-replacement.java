class Solution {
    public long maxProduct(int[] nums) {
        long product = 1;
        long a = 0;
        long b = 0;
        for(int x : nums){
            x = Math.abs(x);
            if(x > a){
                b = a;
                a = x;
            }
            else if(x > b){
                b = x;
            }
        }
        product = a*b*100000;
        return product;
    }
}