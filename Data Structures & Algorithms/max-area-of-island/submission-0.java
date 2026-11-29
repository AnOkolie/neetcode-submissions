class Solution {
    boolean[][] seen;
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        seen = new boolean[m][n];
        int max = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1){
                    max = Math.max(dfs(grid,i,j),max);
                }
            }
        }
        return max;
    }

    public int dfs(int[][]grid, int i, int j){
        int m = grid.length;
        int n = grid[0].length;
        if(i<0 || i >= m || j<0 || j >= n || seen[i][j] || grid[i][j] == 0){
            return 0;
        }

        seen[i][j] = true;
        int sum = 1+dfs(grid,i+1,j)+dfs(grid,i-1,j)+dfs(grid,i,j-1)+dfs(grid,i,j+1);
        return sum;
    }
}
