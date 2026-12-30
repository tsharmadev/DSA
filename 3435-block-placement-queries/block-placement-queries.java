import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

class Solution {
    private int[] seg;
    private int size;

    public List<Boolean> getResults(int[][] queries) {
        int maxVal = 0;
        for (int[] q : queries) {
            maxVal = Math.max(maxVal, q[1]);
        }

        size = maxVal + 1;
        seg = new int[4 * size];

        TreeSet<Integer> obstacles = new TreeSet<>();
        obstacles.add(0);
        obstacles.add(size);

        List<Boolean> result = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int x = q[1];
                int prev = obstacles.lower(x);
                int next = obstacles.higher(x);

                obstacles.add(x);
                update(1, 0, size - 1, x, x - prev);
                if (next < size) {
                    update(1, 0, size - 1, next, next - x);
                }
            } else {
                int x = q[1];
                int sz = q[2];

                int prev = obstacles.floor(x);
                int maxGap = Math.max(x - prev, query(1, 0, size - 1, 0, prev));
                result.add(maxGap >= sz);
            }
        }

        return result;
    }

    private void update(int node, int start, int end, int idx, int val) {
        if (start == end) {
            seg[node] = val;
            return;
        }
        int mid = start + (end - start) / 2;
        if (idx <= mid) {
            update(2 * node, start, mid, idx, val);
        } else {
            update(2 * node + 1, mid + 1, end, idx, val);
        }
        seg[node] = Math.max(seg[2 * node], seg[2 * node + 1]);
    }

    private int query(int node, int start, int end, int l, int r) {
        if (r < start || end < l) {
            return 0;
        }
        if (l <= start && end <= r) {
            return seg[node];
        }
        int mid = start + (end - start) / 2;
        return Math.max(
            query(2 * node, start, mid, l, r),
            query(2 * node + 1, mid + 1, end, l, r)
        );
    }
}