class Solution {
    public int findMaximumXOR(int[] nums) {
        int maxXor = 0;
        int prefixMask = 0;

        for (int bit = 31; bit >= 0; bit--) {
            prefixMask |= (1 << bit);
            Set<Integer> prefixes = new HashSet<>();

            for (int num : nums) {
                prefixes.add(num & prefixMask);
            }

            int candidate = maxXor | (1 << bit);
            for (int prefix : prefixes) {
                if (prefixes.contains(candidate ^ prefix)) {
                    maxXor = candidate;
                    break;
                }
            }
        }

        return maxXor;
    }
}