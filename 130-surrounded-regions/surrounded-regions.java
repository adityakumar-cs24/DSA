class Solution {
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;

        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, -1, 0, 1};

        boolean[][] visited = new boolean[n][m];
        for(int i = 0; i < m; i++){
            if(!visited[0][i] && board[0][i] == 'O'){
                dfs(0, i, board, visited, delrow, delcol);
            }
            if(!visited[n - 1][i] && board[n - 1][i] == 'O'){
                dfs(n - 1, i, board, visited, delrow, delcol);
            }
        }
        for(int i = 0; i < n; i++){
            if(!visited[i][0] && board[i][0] == 'O'){
                dfs(i, 0, board, visited, delrow, delcol);
            }
            if(!visited[i][m - 1] && board[i][m - 1] == 'O'){
                dfs(i, m - 1, board, visited, delrow, delcol);
            }
        }

        for(int i = 0; i < n;  i++){
            for(int j = 0; j < m; j++){
                if(!visited[i][j] && board[i][j] == 'O'){
                    board[i][j] = 'X';
                }
            }
        }
    }
    void dfs(int row, int col, char[][] board, boolean[][] visited, int[] delrow, int[] delcol){
        visited[row][col] = true;
        int n = board.length;
        int m = board[0].length;

        for(int i = 0; i < 4; i++){
            int nr = row + delrow[i];
            int nc = col + delcol[i];
            
            if(nr >= 0 && nr < n && nc >= 0 && nc < m && !visited[nr][nc] && board[nr][nc] == 'O'){
                dfs(nr, nc, board, visited, delrow, delcol);
            }
        }
    }
}