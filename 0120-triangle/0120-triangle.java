class Solution {
    //1.recursive
    // public int f(int i,int j,int m,int n,List<List<Integer>> triangle)
    // {
    //     if(i==0 && j==0) return triangle.get(0).get(0);
    //     if(i<0 || j<0 || j>=triangle.get(i).size()) return Integer.MAX_VALUE;
    //     int x=f(i-1,j-1,m,n,triangle);
    //     int y=f(i-1,j,m,n,triangle);
    //     return triangle.get(i).get(j) + Math.min(x,y); 
    // }

    //2.memoization
    // public int f(int i,int j,int m,int n,List<List<Integer>> triangle,int[][] vis)
    // {
    //     if(i==0 && j==0) return triangle.get(0).get(0);
    //     if(i<0 || j<0 || j>=triangle.get(i).size()) return Integer.MAX_VALUE;
    //     if(vis[i][j]!=Integer.MAX_VALUE) return vis[i][j];
    //     int x=f(i-1,j-1,m,n,triangle,vis);
    //     int y=f(i-1,j,m,n,triangle,vis);
    //     return vis[i][j]=(triangle.get(i).get(j) + Math.min(x,y) ); 
    // }
    public int minimumTotal(List<List<Integer>> triangle) {
        // int m=triangle.size(),n=triangle.get(m-1).size();
        // int r=Integer.MAX_VALUE;
        // for(int i=0;i<n;i++)
        // {
        //     r=Math.min(r,f(m-1,i,m,n,triangle));
        // }
        // return r;

        // int m=triangle.size(),n=triangle.get(m-1).size();
        // int[][] vis=new int[m][n];
        // for(int i=0;i<m;i++) Arrays.fill(vis[i],Integer.MAX_VALUE);
        // int r=Integer.MAX_VALUE;
        // for(int i=0;i<n;i++)
        // {
        //     r=Math.min(r,f(m-1,i,m,n,triangle,vis));
        // }
        // return r;

        //3.Tabulation
        // int m=triangle.size(),n=triangle.get(m-1).size();
        // int[][] dp=new int[m][n];
        // for(int i=0;i<m;i++) Arrays.fill(dp[i],Integer.MAX_VALUE);
        // dp[0][0]=triangle.get(0).get(0);
        // int r=Integer.MAX_VALUE;
        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         if(i!=n-1)
        //         {
        //             dp[i+1][j]=Math.min(dp[i+1][j],dp[i][j]+ triangle.get(i+1).get(j));
        //             dp[i+1][j+1]=Math.min(dp[i+1][j+1],dp[i][j] + triangle.get(i+1).get(j+1));
        //         }
        //         else r=Math.min(r,dp[i][j]);
        //     }
        // }
        // return r;

        //4.Space optimization
        int m=triangle.size(),n=triangle.get(m-1).size();
        int[] dp=new int[n];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=triangle.get(0).get(0);
        int r=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            int[] t=new int[n];
            Arrays.fill(t,Integer.MAX_VALUE);
            for(int j=0;j<=i;j++)
            {
                if(i!=n-1)
                {
                    t[j]=Math.min(t[j],dp[j]+ triangle.get(i+1).get(j));
                    t[j+1]=Math.min(t[j+1],dp[j] + triangle.get(i+1).get(j+1));
                }
                else r=Math.min(r,dp[j]);
            }
            Arrays.fill(dp,Integer.MAX_VALUE);
            for(int j=0;j<n;j++) dp[j]=t[j];
        }
        return r;
    }
}