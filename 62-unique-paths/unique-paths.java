class Solution {
    public int uniquePaths(int m, int n) {
    int dp[][]=new int [m][n];

    for(int N=0;N<n;N++){
        dp [0][N]=1;
    }
    for(int M=0;M<m;M++){
        dp[M][0]=1;

    }

    for(int M=1;M<m;M++){
        for(int N=1;N<n;N++){
            dp[M][N]=dp[M-1][N]+dp[M][N-1];
        }
    }

    return dp[m-1][n-1];




        
    }
}