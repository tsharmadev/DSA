class Solution {
    public int maximumGap(int[] nums) {
        int len = nums.length;
        if (len < 2) {
            return 0;
        }

        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;
        for (int num : nums) {
            lowest = Math.min(lowest, num);
            highest = Math.max(highest, num);
        }

        if (lowest == highest) {
            return 0;
        }

        int bucketWidth = Math.max(1, (highest - lowest) / (len - 1));
        int bucketCount = (highest - lowest) / bucketWidth + 1;

        int[] bucketMin = new int[bucketCount];
        int[] bucketMax = new int[bucketCount];
        boolean[] hasElement = new boolean[bucketCount];
        Arrays.fill(bucketMin, Integer.MAX_VALUE);
        Arrays.fill(bucketMax, Integer.MIN_VALUE);

        for (int num : nums) {
            int idx = (num - lowest) / bucketWidth;
            bucketMin[idx] = Math.min(bucketMin[idx], num);
            bucketMax[idx] = Math.max(bucketMax[idx], num);
            hasElement[idx] = true;
        }

        int largestGap = 0;
        int prevMax = lowest;
        for (int i = 0; i < bucketCount; i++) {
            if (!hasElement[i]) {
                continue;
            }
            largestGap = Math.max(largestGap, bucketMin[i] - prevMax);
            prevMax = bucketMax[i];
        }

        return largestGap;
    }
}