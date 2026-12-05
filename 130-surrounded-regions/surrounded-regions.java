class Solution {

    public void solve(char[][] board) {
         int m=board.length;
        int n=board[0].length;
        boolean[][] visited = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                visited[i][j]=false;
            }
        }
       
        int row;
        int col;
        row=0;
        for(int i=0;i<n;i++){
            if (board[row][i] == 'O' && !visited[row][i]) {
              bfs(board, row, i, visited, q, m, n);
}

        }
        row=m-1;
        for(int i=0;i<n;i++){
            if (board[row][i] == 'O' && !visited[row][i]) {
                bfs(board, row, i, visited, q, m, n);
}

        }
        col=0;
        for(int i=0;i<m;i++){
            if (board[i][col] == 'O' && !visited[i][col]) {
                    bfs(board, i,col, visited, q, m, n);
}

        }
        col=n-1;
        for(int i=0;i<m;i++){
             if (board[i][col] == 'O' && !visited[i][col]) {
                    bfs(board, i,col, visited, q, m, n);
}

        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if((board[i][j]=='O')&&(visited[i][j]==false)){
                   board[i][j]='X';
                }
            }
        }
    }

    void bfs(char[][] mat, int row, int col,
         boolean[][] visited, Queue<int[]> q, int m, int n) {

    int[] delRow = {-1, 0, 1, 0};
    int[] delCol = {0, 1, 0, -1};

    visited[row][col] = true;
    q.add(new int[]{row, col});

    while (!q.isEmpty()) {

        int[] cur = q.poll();

        int r = cur[0];
        int c = cur[1];

        for (int i = 0; i < 4; i++) {

            int nr = r + delRow[i];
            int nc = c + delCol[i];

            if (nr >= 0 && nr < m &&
                nc >= 0 && nc < n &&
                mat[nr][nc] == 'O' &&
                !visited[nr][nc]) {

                visited[nr][nc] = true;
                q.add(new int[]{nr, nc});
            }
        }
    }
}
}