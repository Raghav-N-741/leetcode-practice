class Solution {
    public int f(int i,int j,String t1,String t2,int[][] dp)
    {
        if(i==0)
        {
            while(j>=0)
            {
                if(t1.charAt(i)==t2.charAt(j)) return 1;
                j--;
            }
            return 0;
        }
        if(j==0)
        {
            while(i>=0)
            {
                if(t1.charAt(i)==t2.charAt(j)) return 1;
                i--;
            }
            return 0;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        int a=0,b=0,c=0,d=0;
        if(t1.charAt(i)==t2.charAt(j)) d=1 + f(i-1,j-1,t1,t2,dp);
        else
        {
            a=f(i-1,j,t1,t2,dp);
            b=f(i,j-1,t1,t2,dp);
            c=f(i-1,j-1,t1,t2,dp);
        }
        return dp[i][j]=Math.max(Math.max(a,b),Math.max(c,d));

    }
    public int longestCommonSubsequence(String t1, String t2) {
        // return f(t1.length()-1,t2.length()-1,t1,t2);

        int[][] dp=new int[t1.length()][t2.length()];
        for(int i=0;i<t1.length();i++) Arrays.fill(dp[i],-1);
        return f(t1.length()-1,t2.length()-1,t1,t2,dp);

    }
}