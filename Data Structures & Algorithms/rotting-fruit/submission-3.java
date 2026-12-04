class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int time = 0;
        boolean[][] vis = new boolean[m][n];

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;

        // Add all initially rotten oranges
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i, j});
                    vis[i][j] = true;
                }
                else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        if(fresh == 0) return 0;

        int[][] dir = {{1,0}, {-1,0}, {0,1}, {0,-1}};

        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            for(int k = 0; k < size; k++){
                int[] cur = q.poll();

                for(int[] d : dir){
                    int i = cur[0] + d[0];
                    int j = cur[1] + d[1];

                    if(i >= 0 && i < m && j >= 0 && j < n && grid[i][j] == 1 && !vis[i][j]){
                        grid[i][j] = 2;
                        vis[i][j] = true;
                        fresh--;
                        q.add(new int[]{i, j});
                    }
                }
            }
            time++;
        }
        return fresh == 0 ? time : -1;
    }
}