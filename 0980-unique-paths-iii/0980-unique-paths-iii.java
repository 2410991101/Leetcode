class Solution {
    public int uniquePathsIII(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int sx=0,sy=0,empty=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    sx=i;
                    sy=j;
                }
                if(grid[i][j]==0 || grid[i][j]==1){
                    empty++;
                }
            }
        }
        return dfs(grid,sx,sy,empty);
    }
    static int dfs(int[][] grid,int i,int j,int left){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || grid[i][j]==-1){return 0;}
        if(grid[i][j]==2){
            return left==0?1:0;
        }
        int temp = grid[i][j];
        grid[i][j]=-1;
        left--;
        int paths = dfs(grid,i+1,j,left)
                    +dfs(grid,i-1,j,left)+dfs(grid,i,j+1,left)+ dfs(grid,i,j-1,left);
                    grid[i][j]=temp;
                    return paths;
    }
}