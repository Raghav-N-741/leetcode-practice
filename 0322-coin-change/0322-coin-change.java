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
    public int f(int i,int amount,int[] coins,int[][] dp)
    {
       if(amount==0) return 0;
       if(amount<0 || i==-1) return Integer.MAX_VALUE;
       if(dp[i][amount]!=-1) return dp[i][amount];
       int pick=Integer.MAX_VALUE;
       if(amount>=coins[i]) 
       {
            int t=f(i,amount-coins[i],coins,dp);
            if(t!=Integer.MAX_VALUE) pick=1 + t;
       }
       int notpick=f(i-1,amount,coins,dp);
       return dp[i][amount]=Math.min(pick,notpick);
    }
    public int coinChange(int[] coins, int amount) {
        // int r=f(coins.length-1,amount,coins);
        // return r==Integer.MAX_VALUE ? -1 : r;

        int[][] dp=new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++) Arrays.fill(dp[i],-1);
        int r=f(coins.length-1,amount,coins,dp);
        return r==Integer.MAX_VALUE ? -1 : r;
    }
}