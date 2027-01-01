class Solution {
    public boolean isPalindrome(int x) {

        // Negative numbers are not palindromes.
        // Numbers ending in 0 cannot be palindromes, except 0 itself.
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;

        // Reverse only half of the number to avoid integer overflow.
        while (x > reversedHalf) {
            int digit = x % 10;
            reversedHalf = reversedHalf * 10 + digit;
            x = x / 10;
        }

        // For odd-length numbers, ignore the middle digit.
        return x == reversedHalf || x == reversedHalf / 10;
    }
}