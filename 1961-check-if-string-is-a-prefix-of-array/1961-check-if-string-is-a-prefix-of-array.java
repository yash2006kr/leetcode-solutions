class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            int wordLen = word.length();

            // Word would overshoot s
            if (i + wordLen > n) {
                return false;
            }

            // Compare word against s starting at index i
            for (int j = 0; j < wordLen; j++) {
                if (s.charAt(i + j) != word.charAt(j)) {
                    return false;
                }
            }

            i += wordLen;

            // Matched all of s using a prefix of words
            if (i == n) {
                return true;
            }
        }

        return false;
    }
}