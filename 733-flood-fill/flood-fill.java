import java.util.*;

class Solution {

    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {

        int m = image.length;
        int n = image[0].length;

        int originalColor = image[sr][sc];

        if (originalColor == newColor) {
            return image;
        }

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{sr, sc});

        image[sr][sc] = newColor;

        int[][] directions = {
            {-1, 0}, // up
            {1, 0},  // down
            {0, -1}, // left
            {0, 1}   // right
        };

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int row = current[0];
            int col = current[1];

            for (int[] direction : directions) {

                int newRow = row + direction[0];
                int newCol = col + direction[1];

                if (newRow >= 0 && newRow < m &&
                    newCol >= 0 && newCol < n &&
                    image[newRow][newCol] == originalColor) {

                
                    image[newRow][newCol] = newColor;

                    queue.add(new int[]{newRow, newCol});
                }
            }
        }

        return image;
    }
}