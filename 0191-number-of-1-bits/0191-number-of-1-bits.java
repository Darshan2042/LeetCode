class Solution {
    public int hammingWeight(int n) {
        String s1 = Integer.toBinaryString(n);
        int count = check(s1);
        return count;
    }

    public int check(String s){
        int count = 0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '1'){
                count++;
            }
        }
        return count;
    }
}