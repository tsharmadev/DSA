class Solution {
    public long sumDigitDifferences(int[] nums) {
        int n = nums.length;
        long total = 0;

        while (nums[0] > 0) {
            int[] freq = new int[10];
            for (int i = 0; i < n; i++) {
                freq[nums[i] % 10]++;
                nums[i] /= 10;
            }

            for (int c : freq) {
                total += (long) c * (n - c);
            }
        }

        return total / 2;
    }
}