class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(char ch : arr){
            if(Character.isLetterOrDigit(ch)){
                sb.append(Character.toLowerCase(ch));
            }
        }
        return check(new String(sb));
    }

    public boolean check(String s){
        char[] arr = s.toCharArray();
        int low = 0;
        int high = s.length()-1;
        while (low < high){
            if(arr[low] != arr[high]){
                return false;
            }
            low++;
            high--;
        }
        return true;
    }
}