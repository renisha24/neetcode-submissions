class Solution {
    public boolean isPalindrome(String s) {
        char[] carr = s.toLowerCase().toCharArray();
        if (carr.length == 1) {
            return true;
        }
        int i = 0, j = carr.length - 1;
        while (i <= j) {
            if (!alphaNum(carr[i])) {
                i++;
                continue;
            }
            if(!alphaNum(carr[j]))  {
                j--;
                continue;
            }

            if (carr[i] != carr[j]) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
      public boolean alphaNum(char c) {
        return (c >= 'A' && c <= 'Z' ||
                c >= 'a' && c <= 'z' ||
                c >= '0' && c <= '9');
    }
}
