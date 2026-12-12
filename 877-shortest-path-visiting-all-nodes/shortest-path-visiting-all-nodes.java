import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        if (n == 1) {
            return 0;
        }

        int fullMask = (1 << n) - 1;
        boolean[][] visited = new boolean[n][1 << n];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int startMask = 1 << i;
            visited[i][startMask] = true;
            queue.offer(new int[]{i, startMask, 0});
        }

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int node = curr[0];
            int mask = curr[1];
            int dist = curr[2];

            for (int next : graph[node]) {
                int nextMask = mask | (1 << next);

                if (nextMask == fullMask) {
                    return dist + 1;
                }

                if (!visited[next][nextMask]) {
                    visited[next][nextMask] = true;
                    queue.offer(new int[]{next, nextMask, dist + 1});
                }
            }
        }

        return -1;
    }
}