class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if(grid[0][0] == 1 || grid[m-1][n-1] == 1)
        return -1;

        Queue<int[]> q = new LinkedList<>();
        int count =0;
        int [] []dist = new int [m][n];
        for(int i =0 ; i<m ; i++)
        {
            Arrays.fill(dist[i],-1);
        }
        dist[0][0] = 1;
        q.offer(new int[]{0,0});
        int directions[][] = { {-1,0} , {1,0} , {0,-1} , {0,1} , {1,1}, {-1,-1} , {-1,1},{1,-1}};
        while(!q.isEmpty())
        {
            int curr[] = q.poll();
              int r = curr[0];
              int c = curr[1];
                if (r == m-1 && c == n-1) {
                return dist[r][c];
            }
              for(int dir[] : directions)
              {
                  int nr = dir[0] + r;
                  int nc = dir[1] + c;
                   if(nr >=0 && nc>=0 && nr <m && nc<n && dist[nr][nc] == -1  && grid[nr][nc]==0)
                   {
                    dist[nr][nc] = dist[r][c] +1;
                    q.offer(new int[] {nr,nc}); 
                   } 
              }
        }
   return -1;
    }
}