class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                sb.append(ch);
            }
            if(Character.isDigit(ch)){
                int shift = ch - '0';
                char newChar = (char)(s.charAt(i - 1) + shift);
                sb.append(newChar);
            }
        }
        return sb.toString();
    }
}