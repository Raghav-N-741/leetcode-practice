class Solution {
    public int f(int i,int target,int[] nums)
    {
        if(i==0)
        {
            if(target==nums[i] && target==-nums[i]) return 2;
            if(target==nums[i] || target==-nums[i]) return 1;
            return 0;
        }
        int a=f(i-1,target-nums[i],nums);
        int b=f(i-1,target+nums[i],nums);
        return a+b;
    }
    public int findTargetSumWays(int[] nums, int target) {
        return f(nums.length-1,target,nums);
    }
}