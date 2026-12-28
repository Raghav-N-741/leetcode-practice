class Solution {
    //1.recursive not the best way
    // public boolean f(int ind,int a,int b,int[] nums)
    // {
    //     if(ind==0) return a+nums[0]==b || a==nums[0]+b;
    //     return f(ind-1,a+nums[ind],b,nums) || f(ind-1,a,b+nums[ind],nums);
    // }

    //2.memoization
    // public boolean f(int ind,int sum,int[] nums,int[][] dp)
    // {
    //     if(sum==0) return true;
    //     if(sum<0) return false;
    //     if(ind==0) return sum==nums[0];
    //     if(dp[ind][sum]!=0) return dp[ind][sum]==1 ? false : true;
    //     if(f(ind-1,sum-nums[ind],nums,dp) || f(ind-1,sum,nums,dp)) dp[ind][sum]=2;
    //     else dp[ind][sum]=1;
    //     return dp[ind][sum]==1 ? false : true;
    // }
    public boolean canPartition(int[] nums) {
        //return f(nums.length-1,0,0,nums);

        // int sum=0;
        // for(int i=0;i<nums.length;i++) sum+=nums[i];
        // int[][] dp=new int[nums.length][sum+1];
        // if(sum%2==1) return false;
        // return f(nums.length-1,sum/2,nums,dp);
        // int sum=0;

        //3.Tabulation
        // int sum=0;
        // for(int i=0;i<nums.length;i++) sum+=nums[i];
        // if(sum%2==1) return false;
        // boolean[][] dp=new boolean[nums.length][sum/2+1];
        // for(int i=0;i<nums.length;i++) dp[i][0]=true;
        // if(nums[0]<=sum/2) dp[0][nums[0]]=true;
        // for(int i=1;i<nums.length;i++)
        // {
        //     for(int j=1;j<=sum/2;j++)
        //     {
        //         if(i-1>=0 && dp[i-1][j]) dp[i][j]=true;
        //         if(i-1>=0 && nums[i]<=j && dp[i-1][j-nums[i]]) dp[i][j]=true;
        //     }
        // }
        // return dp[nums.length-1][sum/2];/

        //4.Space optimized
        int sum=0;
        for(int i=0;i<nums.length;i++) sum+=nums[i];
        if(sum%2==1) return false;
        boolean[] dp=new boolean[sum/2+1];
        dp[0]=true;
        if(nums[0]<=sum/2) dp[nums[0]]=true;
        for(int i=1;i<nums.length;i++)
        {
            boolean[] temp=new boolean[sum/2+1];
            temp[0]=true;
            for(int j=1;j<=sum/2;j++)
            {
                if(dp[j]) temp[j]=true;
                if(nums[i]<=j && dp[j-nums[i]]) temp[j]=true;
            }
            dp=Arrays.copyOf(temp,sum/2+1);
        }
        return dp[sum/2];
    }
}