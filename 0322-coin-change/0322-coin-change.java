class Solution {
    // public int f(int i,int amount,int[] coins)
    // {
    //    if(amount==0) return 0;
    //    if(amount<0 || i==-1) return Integer.MAX_VALUE;
    //    int pick=Integer.MAX_VALUE;
    //    if(amount>=coins[i]) 
    //    {
    //         int t=f(i,amount-coins[i],coins);
    //         if(t!=Integer.MAX_VALUE) pick=1 + t;
    //    }
    //    int notpick=f(i-1,amount,coins);
    //    return Math.min(pick,notpick);
    // }

    //2.memoization
    // public int f(int i,int amount,int[] coins,int[][] dp)
    // {
    //    if(amount==0) return 0;
    //    if(amount<0 || i==-1) return Integer.MAX_VALUE;
    //    if(dp[i][amount]!=-1) return dp[i][amount];
    //    int pick=Integer.MAX_VALUE;
    //    if(amount>=coins[i]) 
    //    {
    //         int t=f(i,amount-coins[i],coins,dp);
    //         if(t!=Integer.MAX_VALUE) pick=1 + t;
    //    }
    //    int notpick=f(i-1,amount,coins,dp);
    //    return dp[i][amount]=Math.min(pick,notpick);
    // }
    public int coinChange(int[] coins, int amount) {
        // int r=f(coins.length-1,amount,coins);
        // return r==Integer.MAX_VALUE ? -1 : r;

        // int[][] dp=new int[coins.length][amount+1];
        // for(int i=0;i<coins.length;i++) Arrays.fill(dp[i],-1);
        // int r=f(coins.length-1,amount,coins,dp);
        // return r==Integer.MAX_VALUE ? -1 : r;

        // int[][] dp=new int[coins.length][amount+1];
        // for(int i=0;i<coins.length;i++)
        // {
        //     for(int j=0;j<=amount;j++)
        //     {
        //         if(j==0) dp[i][j]=0;
        //         else
        //         {
        //             int x=Integer.MAX_VALUE;
        //             int y=Integer.MAX_VALUE;
        //             if(j>=coins[i] && dp[i][j-coins[i]]!=Integer.MAX_VALUE) x=dp[i][j-coins[i]] + 1;
        //             if(i-1>=0 && dp[i-1][j]!=Integer.MAX_VALUE) y=dp[i-1][j];
        //             dp[i][j]=Math.min(x,y);
        //         }
        //     }
        // }
        // return dp[coins.length-1][amount]==Integer.MAX_VALUE ? -1 : dp[coins.length-1][amount];

        //4.Space optimized to a single array
        int[] prev=new int[amount+1];
        for(int i=0;i<coins.length;i++)
        {
            for(int j=0;j<=amount;j++)
            {
                if(j==0) prev[j]=0;
                else
                {
                    int x=Integer.MAX_VALUE;
                    int y=Integer.MAX_VALUE;
                    if(j>=coins[i] && prev[j-coins[i]]!=Integer.MAX_VALUE) x=prev[j-coins[i]] + 1;
                    if(i-1>=0 && prev[j]!=Integer.MAX_VALUE) y=prev[j];
                    prev[j]=Math.min(x,y);
                }
            }
        }
        return prev[amount]==Integer.MAX_VALUE ? -1 : prev[amount];
    }
}