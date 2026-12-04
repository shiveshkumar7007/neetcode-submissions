class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        if(grid.length == 0){
            return 0;
        }

        int max = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                int area = dfs(grid, i, j);
                max = Math.max(area, max);
            }
        }
        return max;
    }

    public int dfs(int[][] grid, int i, int j){
        int m = grid.length;
        int n = grid[0].length;
        if(i < 0 || i >= m || j < 0 || j >= n || grid[i][j] == 0){
            return 0;
        }

        grid[i][j] = 0;
        return 1 + dfs(grid, i+1, j)
                 + dfs(grid, i-1, j)
                 + dfs(grid, i, j+1)
                 + dfs(grid, i, j-1);
    }
}
