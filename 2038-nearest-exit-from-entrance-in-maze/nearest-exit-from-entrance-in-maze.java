class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int n = maze.length;
        int m = maze[0].length;

        int er = entrance[0];
        int ec = entrance[1];

        boolean[][] visited = new boolean[n][m];
        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, -1, 0, 1};

        return bfs(er, ec, maze, visited, delrow, delcol);
    }
    int bfs(int row, int col, char[][] maze, boolean[][] visited, int[] delrow, int[] delcol){
        int n = maze.length;
        int m = maze[0].length;

        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{row, col});
        visited[row][col] = true;

        int count = 0;

        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                int[] cur = q.poll();
                int r = cur[0];
                int c = cur[1];

                
                for(int j = 0; j < 4; j++){
                    int nr = r + delrow[j];
                    int nc = c + delcol[j];

                    if(nr >= 0 && nr < n && nc >= 0 && nc < m
                        && !visited[nr][nc] && maze[nr][nc] == '.'){
                            
                            if(nr == 0 || nc == 0 || nr == n - 1 || nc == m - 1){
                                return count + 1;
                            }
                            visited[nr][nc] = true;
                            q.offer(new int[]{nr, nc});
                        }
                }
            }    
            count++;
        }
        return -1;
    }
}