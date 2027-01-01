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

    public int f(int i,int target,int[] nums,Map<String,Integer> m)
    {
        if(i==0)
        {
            if(target==nums[i] && target==-nums[i]) return 2;
            if(target==nums[i] || target==-nums[i]) return 1;
            return 0;
        }
        String t=i + " " + target;
        if(m.getOrDefault(t,-1)!=-1) return m.get(t);
        int a=f(i-1,target-nums[i],nums,m);
        int b=f(i-1,target+nums[i],nums,m);
        m.put(t,a+b);
        return a+b;
    }

    
    public int findTargetSumWays(int[] nums, int target) {
        Map<String,Integer> m=new HashMap<>();
        return f(nums.length-1,target,nums,m);
    }
}