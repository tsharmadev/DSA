class Solution {
    public int numTrees(int n) {
        int[] ways = new int[n + 1];
        ways[0] = 1;
        ways[1] = 1;
        
        // Build up the count for every tree size from 2 up to n
        for (int nodes = 2; nodes <= n; nodes++) {
            
            for (int root = 1; root <= nodes; root++) {
                int leftNodes = root - 1;
                int rightNodes = nodes - root;
                
                ways[nodes] += ways[leftNodes] * ways[rightNodes];
            }
        }
        
        return ways[n];
    }
}