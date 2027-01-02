//should do like split into 2 subsets sum
class Solution {
    // public int f(int i,int target,int[] nums)
    // {
    //     if(i==0)
    //     {
    //         if(target==nums[i] && target==-nums[i]) return 2;
    //         if(target==nums[i] || target==-nums[i]) return 1;
    //         return 0;
    //     }
    //     int a=f(i-1,target-nums[i],nums);
    //     int b=f(i-1,target+nums[i],nums);
    //     return a+b;
    // }

    // public int f(int i,int target,int[] nums,Map<String,Integer> m)
    // {
    //     if(i==0)
    //     {
    //         if(target==nums[i] && target==-nums[i]) return 2;
    //         if(target==nums[i] || target==-nums[i]) return 1;
    //         return 0;
    //     }
    //     String t=i + " " + target;
    //     if(m.getOrDefault(t,-1)!=-1) return m.get(t);
    //     int a=f(i-1,target-nums[i],nums,m);
    //     int b=f(i-1,target+nums[i],nums,m);
    //     m.put(t,a+b);
    //     return a+b;
    // }

    
    public int findTargetSumWays(int[] nums, int target) {
        // Map<String,Integer> m=new HashMap<>();
        // return f(nums.length-1,target,nums,m);

        int sum=0;
        for(int i:nums) sum+=i;
        if(Math.abs(target)>sum) return 0;
        int offset=sum;
        int[][] dp=new int[nums.length][2*sum+1];
        dp[0][nums[0] + offset]+=1;
        dp[0][-nums[0] + offset]+=1;
        for(int i=1;i<nums.length;i++)
        {
            for(int j=-sum;j<=sum;j++)
            {
                int x=0,y=0;
                if(j-nums[i]>=-sum) x=dp[i-1][j-nums[i]+offset];
                if(j+nums[i]<=sum) y=dp[i-1][j+nums[i]+offset];
                dp[i][j+offset]=x+y;
            }
        }
        return dp[nums.length-1][target+offset];
    }
}