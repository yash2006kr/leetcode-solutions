class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        java.util.Arrays.fill(lastPos, -1);

        long total = 0;
        long currentEndingAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            currentEndingAppeal += i - lastPos[idx];
            lastPos[idx] = i;
            total += currentEndingAppeal;
        }

        return total;
    }
}