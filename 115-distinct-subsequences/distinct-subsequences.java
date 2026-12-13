class Solution {
    public int numDistinct(String s, String t) {
        int sLen = s.length();
        int tLen = t.length();

        long[] ways = new long[tLen + 1];
        ways[0] = 1;

        for (int i = 1; i <= sLen; i++) {
            char sChar = s.charAt(i - 1);
            for (int j = tLen; j >= 1; j--) {
                if (sChar == t.charAt(j - 1)) {
                    ways[j] += ways[j - 1];
                }
            }
        }

        return (int) ways[tLen];
    }
}