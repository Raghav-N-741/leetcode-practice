class Solution {
    //1.recursive not the best way
    // public boolean f(int ind,int a,int b,int[] nums)
    // {
    //     if(ind==0) return a+nums[0]==b || a==nums[0]+b;
    //     return f(ind-1,a+nums[ind],b,nums) || f(ind-1,a,b+nums[ind],nums);
    // }

    public boolean f(int ind,int sum,int[] nums,int[][] dp)
    {
        if(ind==0) return sum==nums[0];
        if(sum<0) return false;
        if(dp[ind][sum]!=0) return dp[ind][sum]==1 ? false : true;
        if(f(ind-1,sum-nums[ind],nums,dp) || f(ind-1,sum,nums,dp)) dp[ind][sum]=2;
        else dp[ind][sum]=1;
        return dp[ind][sum]==1 ? false : true;
    }
    public boolean canPartition(int[] nums) {
        //return f(nums.length-1,0,0,nums);
        int sum=0;
        for(int i=0;i<nums.length;i++) sum+=nums[i];
        int[][] dp=new int[nums.length][sum+1];
        if(sum%2==1) return false;
        return f(nums.length-1,sum/2,nums,dp);
    }
}