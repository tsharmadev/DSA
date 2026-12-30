class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        final int MOD = 1_000_000_007;
        int[][] dp = new int[n + 1][minProfit + 1];
        dp[0][0] = 1;

        for (int i = 0; i < group.length; i++) {
            int members = group[i];
            int gain = profit[i];

            for (int j = n; j >= members; j--) {
                for (int k = minProfit; k >= 0; k--) {
                    int nextProfit = Math.min(minProfit, k + gain);
                    dp[j][nextProfit] = (dp[j][nextProfit] + dp[j - members][k]) % MOD;
                }
            }
        }

        int total = 0;
        for (int j = 0; j <= n; j++) {
            total = (total + dp[j][minProfit]) % MOD;
        }

        return total;
    }
}