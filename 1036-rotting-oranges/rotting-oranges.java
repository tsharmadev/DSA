class Solution {
    public int orangesRotting(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;
        int minutes = 0;

        // Add all initially rotten oranges to queue
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                }
                else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        // 4 directions: up, down, left, right
        int[] drow = {-1, 1, 0, 0};
        int[] dcol = {0, 0, -1, 1};

        while (!q.isEmpty() && fresh > 0) {

            int size = q.size();
            boolean rotten = false;

            for (int i = 0; i < size; i++) {

                int[] curr = q.poll();

                int row = curr[0];
                int col = curr[1];

                // Check all 4 neighbours
                for (int k = 0; k < 4; k++) {

                    int nrow = row + drow[k];
                    int ncol = col + dcol[k];

                    // Check boundaries and fresh orange
                    if (nrow >= 0 && nrow < n &&
                        ncol >= 0 && ncol < m &&
                        grid[nrow][ncol] == 1) {

                        grid[nrow][ncol] = 2;

                        q.add(new int[]{nrow, ncol});

                        fresh--;
                        rotten = true;
                    }
                }
            }

            // Increment only if at least one orange became rotten
            if (rotten) {
                minutes++;
            }
        }

        return fresh == 0 ? minutes : -1;
    }
}