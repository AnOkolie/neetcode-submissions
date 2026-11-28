class Solution {
    public void islandsAndTreasure(int[][] grid) {
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        int m= grid.length;
        int n = grid[0].length;
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[i].length; j++){
                if(grid[i][j] == 0){
                    queue.offer(new int[]{i,j});
                }
            }
        }
        while(!queue.isEmpty()){
            int[]arr = queue.poll();
            //check all sides looking for land cells
            int i=arr[0];
            int j = arr[1];
            if(i+1 < m && grid[i+1][j] == Integer.MAX_VALUE){
                grid[i+1][j] = grid[i][j]+1;
                queue.offer(new int[]{i+1,j});
            }
            if(i-1 >= 0 && grid[i-1][j] == Integer.MAX_VALUE){
                grid[i-1][j] = grid[i][j]+1;
                queue.offer(new int[]{i-1,j});
            }
            if(j+1 < n && grid[i][j+1] == Integer.MAX_VALUE){
                grid[i][j+1] = grid[i][j]+1;
                queue.offer(new int[]{i,j+1});
            }
            if(j-1 >= 0 && grid[i][j-1] == Integer.MAX_VALUE){
                grid[i][j-1] = grid[i][j]+1;
                queue.offer(new int[]{i,j-1});
            }
        }
    }

}
