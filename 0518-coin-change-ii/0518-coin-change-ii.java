class Solution {
    // public int f(int i,int amount,int[] coins)
    // {
    //     if(amount==0) return 1;
    //     if(i==0)
    //     {
    //         if(amount%coins[0]==0) return 1;
    //         return 0;
    //     }
    //     int notpick=f(i-1,amount,coins);
    //     int pick=0;
    //     if(amount>=coins[i]) pick=f(i,amount-coins[i],coins);
    //     return pick+notpick;
    // }

    public int f(int i,int amount,int[] coins,int[][] dp)
    {
        if(amount==0) return 1;
        if(i==0)
        {
            if(amount%coins[0]==0) return 1;
            return 0;
        }
        if(dp[i][amount]!=-1) return dp[i][amount];
        int notpick=f(i-1,amount,coins,dp);
        int pick=0;
        if(amount>=coins[i]) pick=f(i,amount-coins[i],coins,dp);
        return dp[i][amount]=pick+notpick;
    }

    public int change(int amount, int[] coins) {
        // return f(coins.length-1,amount,coins);

        int[][] dp=new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++) Arrays.fill(dp[i],-1);
        return f(coins.length-1,amount,coins,dp);
    }
}