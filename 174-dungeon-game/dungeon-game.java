class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int rows = dungeon.length;
        int cols = dungeon[0].length;

        int[][] minHp = new int[rows + 1][cols + 1];
        for (int[] row : minHp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        minHp[rows][cols - 1] = 1;
        minHp[rows - 1][cols] = 1;

        for (int r = rows - 1; r >= 0; r--) {
            for (int c = cols - 1; c >= 0; c--) {
                int neededAfterStep = Math.min(minHp[r + 1][c], minHp[r][c + 1]);
                int hpBeforeRoom = neededAfterStep - dungeon[r][c];
                minHp[r][c] = Math.max(1, hpBeforeRoom);
            }
        }

        return minHp[0][0];
    }
}