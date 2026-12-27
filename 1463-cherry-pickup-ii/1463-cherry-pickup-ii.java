class Solution {
    //1.recursion
    // public int f(int i,int j1,int j2,int m,int n,int[][] grid)
    // {
    //     if(j1<0 || j1>=n || j2<0 || j2>=n) return Integer.MIN_VALUE;
    //     if(i==m-1)
    //     {
    //         if(j1==j2) return grid[i][j1];
    //         return grid[i][j1] + grid[i][j2];
    //     } 
    //     int r=Integer.MIN_VALUE;
    //     int[] temp={-1,0,1};
    //     for(int p=0;p<3;p++)
    //     {
    //         for(int q=0;q<3;q++)
    //         {
    //             r=Math.max(r,f(i+1,j1+temp[p],j2+temp[q],m,n,grid));
    //         }
    //     }
    //     if(j1!=j2) return grid[i][j1] + grid[i][j2] + r;
    //     return grid[i][j1] + r;
    // }

    //2.memoization
    // public int f(int i,int j1,int j2,int m,int n,int[][] grid,int[][][] a)
    // {
    //     if(j1<0 || j1>=n || j2<0 || j2>=n) return Integer.MIN_VALUE;
    //     if(i==m-1)
    //     {
    //         if(j1==j2) return grid[i][j1];
    //         return grid[i][j1] + grid[i][j2];
    //     } 
    //     if(a[i][j1][j2]!=Integer.MIN_VALUE) return a[i][j1][j2];
    //     int r=Integer.MIN_VALUE;
    //     int[] temp={-1,0,1};
    //     for(int p=0;p<3;p++)
    //     {
    //         for(int q=0;q<3;q++)
    //         {
    //             r=Math.max(r,f(i+1,j1+temp[p],j2+temp[q],m,n,grid,a));
    //         }
    //     }
    //     if(j1!=j2) return a[i][j1][j2]=grid[i][j1] + grid[i][j2] + r;
    //     return a[i][j1][j2]=grid[i][j1] + r;
    // }
    public int cherryPickup(int[][] grid) {
        // int[][][] a=new int[grid.length][grid[0].length][grid[0].length];
        // for(int i=0;i<grid.length;i++)
        // {
        //     for(int j=0;j<grid[0].length;j++) Arrays.fill(a[i][j],Integer.MIN_VALUE);
        // }
        // return f(0,0,grid[0].length-1,grid.length,grid[0].length,grid,a);

        //3.Tabulation
        int m=grid.length,n=grid[0].length;
        int[][][] a=new int[m][n][n];
        int[] temp={-1,0,1};
        for(int i=m-1;i>=0;i--)
        {
            for(int j1=n-1;j1>=0;j1--)
            {
                for(int j2=n-1;j2>=0;j2--)
                {
                    if(i==m-1)
                    {
                        if(j1==j2) a[m-1][j1][j2]=grid[m-1][j1];
                        else a[m-1][j1][j2]=grid[m-1][j1] + grid[m-1][j2];
                    }
                    else
                    {
                        int t=Integer.MIN_VALUE;
                        for(int p=0;p<3;p++)
                        {
                            for(int q=0;q<3;q++)
                            {
                                int x=Integer.MIN_VALUE;
                                if(j1+temp[p]>=0 && j1+temp[p]<n && j2+temp[q]>=0 && j2+temp[q]<n) t=Math.max(t,a[i+1][j1+temp[p]][j2+temp[q]]);
                            }
                        }
                        a[i][j1][j2]=t;
                        if(j1==j2) a[i][j1][j2]+=grid[i][j1];
                        else a[i][j1][j2]+=grid[i][j1] + grid[i][j2];
                    }
                }
            }
        }
        return a[0][0][n-1];

    }
}