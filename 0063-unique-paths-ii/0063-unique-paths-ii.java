class Solution {
    //1.recursive
    // public int f(int[][] vis,int m,int n,int i,int j)
    // {
    //     if(i<0 || j<0 || vis[i][j]==1) return 0;
    //     if(i==0 && j==0) return 1;
    //     return f(vis,m,n,i-1,j) + f(vis,m,n,i,j-1);
    // }

    //2.memoization
    // public int f(int[][] obs,int[][] vis,int m,int n,int i,int j)
    // {
    //     if(i<0 || j<0 || obs[i][j]==1) return 0;
    //     if(i==0 && j==0) return 1;
    //     if(vis[i][j]!=-1) return vis[i][j];
    //     return vis[i][j]=(f(obs,vis,m,n,i-1,j) + f(obs,vis,m,n,i,j-1) );
    // }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        // int[][] vis=new int[obstacleGrid.length][obstacleGrid[0].length];
        // for(int i=0;i<obstacleGrid.length;i++) Arrays.fill(vis[i],-1);
        // return f(obstacleGrid,vis,obstacleGrid.length,obstacleGrid[0].length,obstacleGrid.length-1,obstacleGrid[0].length-1);

         //3.Tabulation
        // if(obstacleGrid[0][0]==1 || obstacleGrid[obstacleGrid.length-1][obstacleGrid[0].length-1]==1) return 0;
        // int[][] vis=new int[obstacleGrid.length][obstacleGrid[0].length];
        // vis[0][0]=1;
        // for(int i=0;i<obstacleGrid.length;i++)
        // {
        //     for(int j=0;j<obstacleGrid[0].length;j++)
        //     {
        //         if(i+1<obstacleGrid.length && obstacleGrid[i][j]==0) vis[i+1][j]+=vis[i][j];
        //         if(j+1<obstacleGrid[0].length && obstacleGrid[i][j]==0) vis[i][j+1]+=vis[i][j];
        //     }
        // }
        // return vis[obstacleGrid.length-1][obstacleGrid[0].length-1];

        //Space optimized
        int m=obstacleGrid.length,n=obstacleGrid[0].length;
        if(obstacleGrid[0][0]==1 || obstacleGrid[m-1][n-1]==1) return 0;
        int[] d=new int[n];
        for(int i=0;i<m;i++)
        {
            int[] t=new int[n];
            for(int j=0;j<n;j++)
            {
                if(obstacleGrid[i][j]==1) t[j]=0;
                else if(i==0 && j==0) t[j]=1;
                else
                {
                    int x=0,y=0;
                    if(i>0) x=d[j];
                    if(j>0) y=t[j-1];
                    t[j]=x+y;
                }
            }
            for(int j=0;j<n;j++) d[j]=t[j];
        }
        return d[n-1];
    }

}