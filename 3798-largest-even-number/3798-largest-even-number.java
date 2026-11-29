class Solution {
    public String largestEven(String s) {
        String ans = "";
        for(int i=s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            if(ch == '2'){
                ans = s.substring(0,i+1);
                break;
            }
        }
        return ans;
    }
}