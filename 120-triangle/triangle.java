class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int rows = triangle.size();
        int[] minPath = new int[rows];

        List<Integer> baseRow = triangle.get(rows - 1);
        for (int col = 0; col < rows; col++) {
            minPath[col] = baseRow.get(col);
        }

        for (int row = rows - 2; row >= 0; row--) {
            List<Integer> currentRow = triangle.get(row);
            for (int col = 0; col <= row; col++) {
                int bestBelow = Math.min(minPath[col], minPath[col + 1]);
                minPath[col] = currentRow.get(col) + bestBelow;
            }
        }

        return minPath[0];
    }
}