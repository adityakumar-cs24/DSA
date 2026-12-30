
class Solution {
    public int minCost(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[] dr = {0, 0, 1, -1};
        int[] dc = {1, -1, 0, 0};

        int[][] dist = new int[m][n];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        Deque<int[]> deque = new ArrayDeque<>();

        dist[0][0] = 0;
        deque.addFirst(new int[]{0, 0});

        while (!deque.isEmpty()) {

            int[] curr = deque.pollFirst();

            int r = curr[0];
            int c = curr[1];

            for (int k = 0; k < 4; k++) {

                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr < 0 || nr >= m ||
                    nc < 0 || nc >= n) {
                    continue;
                }

                int cost = (grid[r][c] == k + 1) ? 0 : 1;

                int newCost = dist[r][c] + cost;

                if (newCost < dist[nr][nc]) {

                    dist[nr][nc] = newCost;

                    if (cost == 0) {
                        deque.addFirst(new int[]{nr, nc});
                    } else {
                        deque.addLast(new int[]{nr, nc});
                    }
                }
            }
        }

        return dist[m - 1][n - 1];
    }
}
