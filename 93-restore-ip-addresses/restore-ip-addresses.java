class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        backtrack(s, 0, 0, "", res);
        return res;
    }
    private void backtrack(String s, int idx, int dotCount, String currentIP, List<String> res) {
        if (dotCount == 4 && idx == s.length()) {
            res.add(currentIP.substring(0, currentIP.length() - 1));
            return;
        }
        if (dotCount == 4 || idx == s.length()) {
            return;
        }
        for (int i = idx; i < Math.min(idx + 3, s.length()); i++) {
            String part = s.substring(idx, i + 1);
            if (Integer.parseInt(part) > 255 || (part.startsWith("0") && part.length() > 1)) {
                break;
            }
            backtrack(s, i + 1, dotCount + 1, currentIP + part + ".", res);
        }
    }
}