class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        String res = "";
        int cnt = 0;
        Map<String, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i], map.get(arr[i])+1);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        for(int i = 0; i < n; i++){
             if(map.get(arr[i]) == 1){
                cnt++;
            }
            if(cnt == k){
                res += arr[i];
                break;
            }
        }
            return res;
    }
}