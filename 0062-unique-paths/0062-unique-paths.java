class Solution {
    //1.recursive
    // public int f(int m,int n,int i,int j)
    // {
    //     if(i==0 && j==0) return 1;
    //     if(i<0 || j<0) return 0;
    //     return f(m,n,i-1,j) + f(m,n,i,j-1);
    // }

    //2.memoization
    public int f(int[][] vis,int m,int n,int i,int j)
    {
        if(i==0 && j==0) return 1;
        if(i<0 || j<0) return 0;
        if(vis[i][j]!=-1) return vis[i][j];
        return vis[i][j]=(f(vis,m,n,i-1,j) + f(vis,m,n,i,j-1) );
    }

    public int uniquePaths(int m, int n) {
        //return f(m,n,m-1,n-1);
        int[][] vis=new int[m][n];
        for(int i=0;i<m;i++) Arrays.fill(vis[i],-1);
        return f(vis,m,n,m-1,n-1);
    }
}