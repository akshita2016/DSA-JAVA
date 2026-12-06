class Solution {
    public void dfs(int room , List<List<Integer>> rooms , boolean [] visited)
    {
         visited[room] = true;
         for(int node : rooms.get(room))
         {
            if(!visited[node])
            {
                dfs(node,rooms,visited);
            }
         }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        
        boolean [] visited = new boolean[rooms.size()];
         dfs(0,rooms,visited);
        
        for(boolean vis : visited )
        {
         if(!vis) return false;
         
        }
        return true;
    }
}