class Solution {
    public int waysToReachStair(int k) {
        int ways = 0;

        for (int x = 0; x <= 31; x++) {
            long y = (1L << x) - k;
            if (y < 0) {
                continue;
            }
            if (y > x + 1) {
                break;
            }
            ways += (int) nCr(x + 1, (int) y);
        }

        return ways;
    }

    private long nCr(int n, int r) {
        if (r < 0 || r > n) {
            return 0;
        }
        r = Math.min(r, n - r);
        long res = 1;
        for (int i = 1; i <= r; i++) {
            res = res * (n - r + i) / i;
        }
        return res;
    }
}