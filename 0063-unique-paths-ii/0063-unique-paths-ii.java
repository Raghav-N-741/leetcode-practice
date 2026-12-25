class Solution {
    //1.recursive
    // public int f(int[][] vis,int m,int n,int i,int j)
    // {
    //     if(i<0 || j<0 || vis[i][j]==1) return 0;
    //     if(i==0 && j==0) return 1;
    //     return f(vis,m,n,i-1,j) + f(vis,m,n,i,j-1);
    // }

    //2.memoization
    public int f(int[][] obs,int[][] vis,int m,int n,int i,int j)
    {
        if(i<0 || j<0 || obs[i][j]==1) return 0;
        if(i==0 && j==0) return 1;
        if(vis[i][j]!=-1) return vis[i][j];
        return vis[i][j]=(f(obs,vis,m,n,i-1,j) + f(obs,vis,m,n,i,j-1) );
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[][] vis=new int[obstacleGrid.length][obstacleGrid[0].length];
        for(int i=0;i<obstacleGrid.length;i++) Arrays.fill(vis[i],-1);
        return f(obstacleGrid,vis,obstacleGrid.length,obstacleGrid[0].length,obstacleGrid.length-1,obstacleGrid[0].length-1);
    }
}