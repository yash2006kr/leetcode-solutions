class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                sb.append(s.charAt(i));
            } else {
                char prev = s.charAt(i - 1);
                int shiftBy = s.charAt(i) - '0';
                sb.append((char) (prev + shiftBy));
            }
        }
        
        return sb.toString();
    }
}