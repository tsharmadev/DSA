class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        long mod = 1_000_000_007;
        long lcm = (long) a * b / gcd(a, b);

        long low = Math.min(a, b);
        long high = (long) n * Math.min(a, b);

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = mid / a + mid / b - mid / lcm;

            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) (low % mod);
    }

    private int gcd(int x, int y) {
        while (y != 0) {
            int temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
}