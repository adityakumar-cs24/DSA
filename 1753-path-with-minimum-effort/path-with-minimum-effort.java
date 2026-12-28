class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        int[][] dist = new int[n][m];
        for(int[] row : dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(state -> state[0]));
        dist[0][0] = 0;

        pq.offer(new int[]{0, 0, 0});

        int[] dRow = {-1, 0, 1, 0};
        int[] dCol = {0, 1, 0, -1};

        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int curDist = cur[0];
            int r = cur[1];
            int c = cur[2];

            if (curDist != dist[r][c]) {
                continue;
            }

            if (r == n - 1 && c == m - 1) {
                return curDist;
            }
            
            for (int direction = 0; direction < 4; direction++) {
                int nR = r + dRow[direction];
                int nC = c + dCol[direction];
                if (nR < 0 || nR >= n ||
                    nC < 0 || nC >= m) {
                    continue;
                }

                int edgeEffort = Math.abs(
                    heights[r][c] - heights[nR][nC]
                );

                int candidate = Math.max(curDist, edgeEffort);
                if (candidate < dist[nR][nC]) {
                    dist[nR][nC] = candidate;
                    pq.offer(new int[] {candidate, nR, nC});
                }

            }    
        }
        return 0;
    }
}