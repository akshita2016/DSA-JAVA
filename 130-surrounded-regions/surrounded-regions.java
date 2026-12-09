class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        Queue<int[]> q = new LinkedList<>();
        boolean [][] result = new boolean[m][n];
        for(int i =0 ; i<m ; i++)
        {
            Arrays.fill(result[i],false);
        }
        for(int i =0 ; i<m ; i++)
        {
            for(int j =0 ; j<n ;j++)
            {
                if(i == 0 || j ==0 || i== m-1 || j == n-1)
                {
                    if(board[i][j] == 'O')
                    {
                         result[i][j] = true;
                       q.offer(new int[] {i,j});
                    }
                   
                }
            }
        }
        int direction[][] = { {-1,0},{0,1},{1,0},{0,-1}};
         while(!q.isEmpty())
        {
            int curr[] = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int dir[] : direction)
            {
                int nr = dir[0] + r;
                int nc = dir[1] + c;
                if(nr >= 0 && nc >=0 && nr < m && nc < n && board[nr][nc] == 'O' && result[nr][nc] == false)
                {
                   result[nr][nc] = true;

                   q.offer(new int[]{nr, nc});
                }
            }
        }

        for(int i =0 ; i<m ; i++)
        {
            for(int j=0 ; j<n ; j++)
            {
                if(board[i][j] == 'O' && result[i][j] == false)
                board[i][j] = 'X';
            }
        }
    }
}