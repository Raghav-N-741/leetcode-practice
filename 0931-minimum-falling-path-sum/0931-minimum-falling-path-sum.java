class Solution {
    //1.recursive
    // public int f(int[][] matrix,int i,int j,int m,int n)
    // {
    //     if(i==0) return matrix[i][j];
    //     int t=Integer.MAX_VALUE;
    //     if(i-1>=0)t=Math.min(t,matrix[i][j] + f(matrix,i-1,j,m,n));
    //     if(i-1>=0 && j-1>=0) t=Math.min(t,matrix[i][j] + f(matrix,i-1,j-1,m,n));
    //     if(i-1>=0 && j+1<n) t=Math.min(t,matrix[i][j] + f(matrix,i-1,j+1,m,n));
    //     return t;
    // }

    //2.memoization
    // public int f(int[][] matrix,int[][] vis,int i,int j,int m,int n)
    // {
    //     if(i==0) return matrix[i][j];
    //     if(vis[i][j]!=Integer.MAX_VALUE) return vis[i][j];
    //     int t=Integer.MAX_VALUE;
    //     if(i-1>=0)t=Math.min(t,matrix[i][j] + f(matrix,vis,i-1,j,m,n));
    //     if(i-1>=0 && j-1>=0) t=Math.min(t,matrix[i][j] + f(matrix,vis,i-1,j-1,m,n));
    //     if(i-1>=0 && j+1<n) t=Math.min(t,matrix[i][j] + f(matrix,vis,i-1,j+1,m,n));
    //     return vis[i][j]=t;
    // }
    public int minFallingPathSum(int[][] matrix) {
        //1.recursive
        // int m=matrix.length,n=matrix[0].length;
        // int r=Integer.MAX_VALUE;
        // for(int i=0;i<n;i++)
        // {
        //     int t=f(matrix,m-1,i,m,n);
        //     r=Math.min(r,t);
        // }
        // return r;

        // int m=matrix.length,n=matrix[0].length;
        // int[][] dp=new int[m][n];
        // for(int i=0;i<m;i++) Arrays.fill(dp[i],Integer.MAX_VALUE);
        // int m=matrix.length,n=matrix[0].length;
        // int[][] dp=new int[m][n];
        // for(int i=0;i<m;i++) Arrays.fill(dp[i],Integer.MAX_VALUE);
        // int r=Integer.MAX_VALUE;
        // for(int i=0;i<n;i++)
        // {
        //     int t=f(matrix,dp,m-1,i,m,n);
        //     r=Math.min(r,t);
        // }
        // return r;

        //3.Tabulation
        // int m=matrix.length,n=matrix[0].length;
        // int[][] dp=new int[m][n];
        // int r=Integer.MAX_VALUE;
        // for(int i=0;i<m;i++)
        // {
        //     for(int j=0;j<n;j++)
        //     {
        //         if(i==0) dp[i][j]=matrix[i][j];
        //         else
        //         {
        //             int t=Integer.MAX_VALUE;
        //             t=Math.min(t,dp[i-1][j]);
        //             if(j-1>=0) t=Math.min(t,dp[i-1][j-1]);
        //             if(j+1<n) t=Math.min(t,dp[i-1][j+1]);
        //             dp[i][j]=t+matrix[i][j];
        //         }
        //         if(i==m-1) r=Math.min(r,dp[i][j]);
        //     }
        // }
        // return r;

        //4.Space optimized
        int m=matrix.length,n=matrix[0].length;
        int[] dp=new int[n];
        int r=Integer.MAX_VALUE;
        for(int i=0;i<m;i++)
        {
            int[] temp=new int[n];
            for(int j=0;j<n;j++)
            {
                if(i==0) temp[j]=matrix[i][j];
                else
                {
                    int t=Integer.MAX_VALUE;
                    t=Math.min(t,dp[j]);
                    if(j-1>=0) t=Math.min(t,dp[j-1]);
                    if(j+1<n) t=Math.min(t,dp[j+1]);
                    temp[j]=t+matrix[i][j];
                }
                if(i==m-1) r=Math.min(r,temp[j]);
            }
            for(int j=0;j<n;j++) dp[j]=temp[j];
        }
        return r;

    }
}