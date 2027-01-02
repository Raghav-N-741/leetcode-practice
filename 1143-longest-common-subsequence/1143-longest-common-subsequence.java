class Solution {
    public int f(int i,int j,String t1,String t2,int[][] dp)
    {
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(t1.charAt(i)==t2.charAt(j)) return 1 + f(i-1,j-1,t1,t2,dp);
        return dp[i][j]=Math.max(f(i-1,j,t1,t2,dp),f(i,j-1,t1,t2,dp));
    }
    public int longestCommonSubsequence(String t1, String t2) {
        // return f(t1.length()-1,t2.length()-1,t1,t2);

        // int[][] dp=new int[t1.length()][t2.length()];
        // for(int i=0;i<t1.length();i++) Arrays.fill(dp[i],-1);
        // return f(t1.length()-1,t2.length()-1,t1,t2,dp);

        // int[][] dp=new int[t1.length()][t2.length()];
        // for(int i=0;i<t1.length();i++)
        // {
        //     for(int j=0;j<t2.length();j++)
        //     {
        //         if(t1.charAt(i)==t2.charAt(j)) 
        //         {
        //             dp[i][j]=1;
        //             if(i-1>=0 && j-1>=0) dp[i][j]+=dp[i-1][j-1];
        //         }
        //         else
        //         {
        //             int x=0,y=0;
        //             if(i-1>=0) x=dp[i-1][j];
        //             if(j-1>=0) y=dp[i][j-1];
        //             dp[i][j]=Math.max(x,y);
        //         }
        //     }
        // }
        // return dp[t1.length()-1][t2.length()-1];

        int[] prev=new int[t2.length()];
        int[] t=new int[t2.length()];
        for(int i=0;i<t1.length();i++)
        {
            for(int j=0;j<t2.length();j++)
            {
                if(t1.charAt(i)==t2.charAt(j)) 
                {
                    t[j]=1;
                    if(i-1>=0 && j-1>=0) t[j]+=prev[j-1];
                }
                else
                {
                    int x=0,y=0;
                    if(i-1>=0) x=prev[j];
                    if(j-1>=0) y=t[j-1];
                    t[j]=Math.max(x,y);
                }
            }
            prev=Arrays.copyOf(t,t2.length());
        }
        return prev[t2.length()-1];
    }
}