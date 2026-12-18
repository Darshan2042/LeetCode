class Solution {
    public boolean isSameAfterReversals(int num) {
        int rev1 = check(num);
        int rev2 = check(rev1);
        return rev2 == num;
    }

    public int check(int num) {
        int temp = num;
        int rev = 0;
        while(temp != 0){
            int digit = temp % 10;
            rev = rev * 10 + digit;
            temp /= 10;
        }
        return rev;
    }
}