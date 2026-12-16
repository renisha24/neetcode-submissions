class Solution {
    public boolean checkInclusion(String s1, String s2) {
    if (s1.length() > s2.length()) {
        return false;
    }

    int[] s1Count = new int[26];
    for (char c : s1.toCharArray()) {
        s1Count[c - 'a']++;
    }

    int[] subS = new int[26];
    for (int r = 0; r < s2.length(); r++) {
        char c = s2.charAt(r);
        subS[c - 'a']++;

        if (r >= s1.length() - 1) {
            if (Arrays.equals(s1Count, subS)) {
                return true;
            }
            char leftChar = s2.charAt(r + 1 - s1.length());
            subS[leftChar - 'a']--;
        }
    }
    return false;
}


    
}
