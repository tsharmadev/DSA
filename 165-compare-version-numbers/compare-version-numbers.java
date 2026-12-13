class Solution {
    public int compareVersion(String version1, String version2) {
        int len1 = version1.length();
        int len2 = version2.length();
        int idx1 = 0;
        int idx2 = 0;

        while (idx1 < len1 || idx2 < len2) {
            int rev1 = 0;
            while (idx1 < len1 && version1.charAt(idx1) != '.') {
                rev1 = rev1 * 10 + (version1.charAt(idx1) - '0');
                idx1++;
            }

            int rev2 = 0;
            while (idx2 < len2 && version2.charAt(idx2) != '.') {
                rev2 = rev2 * 10 + (version2.charAt(idx2) - '0');
                idx2++;
            }

            if (rev1 < rev2) {
                return -1;
            }
            if (rev1 > rev2) {
                return 1;
            }

            idx1++;
            idx2++;
        }

        return 0;
    }
}