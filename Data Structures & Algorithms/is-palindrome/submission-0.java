class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;
        while(l < r) {
            char left = s.charAt(l);
            char right = s.charAt(r);
            System.out.println("left ==> " + left);
            System.out.println("left check ==> " + Character.isLetterOrDigit(left));
            System.out.println("right ==> " + right);
            System.out.println("right check ==> " + Character.isLetterOrDigit(right));
            if(!Character.isLetterOrDigit(left)) {
                l++;
                continue;
            }
            if(!Character.isLetterOrDigit(right)) {
                r--;
                continue;
            }
            if(Character.toUpperCase(left) != Character.toUpperCase(right)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
