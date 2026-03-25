class Solution {
    public boolean canPartitionGrid(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        long sum = 0;
        for(int[] ele: grid){
            for(int ele1: ele){
                sum += ele1;
            }
        }
        long part = 0;
        for(int i = 0;i < row;i++){
            for(int j = 0;j < col;j++){
                part += grid[i][j];
            }
            if(sum-part == part){
                return true;
            }
        }
        part = 0;
        for(int i = 0;i < col;i++){
            for(int j = 0;j < row;j++){
                part += grid[j][i];
            }
            if(sum-part == part){
                return true;
            }
        }
        return false;
    }
}