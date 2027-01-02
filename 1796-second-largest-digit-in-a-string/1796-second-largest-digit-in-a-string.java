class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                sb.append(c);
            }
        }
        int lar = -1;
        int slar = -1;
        for(int i = 0; i < sb.length(); i++){
            int num = sb.charAt(i) - '0';
            if(num > lar){
                slar = lar;
                lar = num;
            }
            else if(num > slar && num != lar){
                slar = num;
            }
        }
        return slar;
    }
}