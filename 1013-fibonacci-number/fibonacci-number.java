class Solution {
    static int []dp=new int[100];
    
    public int fib(int n) {
        Arrays.fill(dp,-1);
        if(n<=1){
            return n;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n]=fib(n-1)+fib(n-2);
        return dp[n];
    }
}