class Solution {
    public int orangesRotting(int[][] grid) {
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        int m = grid.length;
        int n = grid[0].length;
        int res = 0;
        int freshCount = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i,j});
                }
                if(grid[i][j] == 1){
                    freshCount++;
                }
            }
        }
        while(!queue.isEmpty() && freshCount > 0){
            int size = queue.size();
            System.out.println(freshCount);
            for(int x=0; x<size; x++){
                int[] arr = queue.poll();
                int i= arr[0];
                int j = arr[1];
                if(i+1 < m && grid[i+1][j] == 1){
                    grid[i+1][j] = 2;
                    freshCount--;
                    queue.offer(new int[]{i+1,j});
                }
                if(i-1 >= 0 && grid[i-1][j] == 1){
                    grid[i-1][j] = 2;
                    freshCount--;
                    queue.offer(new int[]{i-1,j});
                }
                if(j+1 < n && grid[i][j+1] == 1){
                    grid[i][j+1] = 2;
                    freshCount--;
                    queue.offer(new int[]{i,j+1});
                }
                if(j-1 >= 0 && grid[i][j-1] == 1){
                    grid[i][j-1] = 2;
                    freshCount--;
                    queue.offer(new int[]{i,j-1});
                }
            }
            res++;
        }
        return freshCount == 0 ? res : -1;
    }
}
