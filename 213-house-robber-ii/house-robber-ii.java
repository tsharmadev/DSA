class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }

        int skipLast = robLinear(nums, 0, n - 2);
        int skipFirst = robLinear(nums, 1, n - 1);

        return Math.max(skipLast, skipFirst);
    }

    private int robLinear(int[] nums, int start, int end) {
        int prevTwo = 0;
        int prevOne = 0;

        for (int i = start; i <= end; i++) {
            int current = Math.max(prevOne, prevTwo + nums[i]);
            prevTwo = prevOne;
            prevOne = current;
        }

        return prevOne;
    }
}