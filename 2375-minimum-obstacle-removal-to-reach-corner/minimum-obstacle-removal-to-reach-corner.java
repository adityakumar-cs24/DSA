class Solution {
    public int minimumObstacles(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        Deque<int[]> q = new LinkedList<>();
        int[][] visited = new int[row][col];
        for (int[] arr : visited) Arrays.fill(arr, Integer.MAX_VALUE);

        if (grid[0][0] == 1) {
            q.offer(new int[]{0, 0, 1});
            visited[0][0] = 1;
        } else {
            q.offer(new int[]{0, 0, 0});
            visited[0][0] = 0;
        }

        int[] X = {1, 0, -1, 0};
        int[] Y = {0, -1, 0, 1};

        while (!q.isEmpty()) {
            int[] cur = q.pollFirst();
            int cur_x = cur[0];
            int cur_y = cur[1];
            int cur_e = cur[2];

            if (cur_x == row - 1 && cur_y == col - 1) return cur_e;
            if (cur_e > visited[cur_x][cur_y]) continue;

            for (int i = 0; i < 4; i++) {
                int next_x = cur_x + X[i];
                int next_y = cur_y + Y[i];
                if (next_x >= row || next_x < 0 || next_y >= col || next_y < 0) continue;

                int next_e = cur_e + grid[next_x][next_y];

                if (next_e >= visited[next_x][next_y]) continue;

                visited[next_x][next_y] = next_e;

                if (grid[next_x][next_y] == 0) {
                    q.addFirst(new int[]{next_x, next_y, next_e});
                } else {
                    q.addLast(new int[]{next_x, next_y, next_e});
                }           
            }
        }

        return visited[row - 1][col - 1];
    }
}