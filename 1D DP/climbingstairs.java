
import java.util.Arrays;

public class climbingstairs {
    public static int helper1(int n){
        if(n == 0 || n == 1) return 1;
        return helper1(n-1) + helper1(n-2); 
    }
    // memoization
    public static int helper2(int n,int dp[]){
        if(n <=1) return 1;

        if(dp[n] != -1){
            return dp[n];
        }

        dp[n]=helper2(n-1, dp) + helper2(n-2,dp);
        return dp[n];
    }
    // Tabulation 
    public static int helper3(int n,int dp[]){
        if(n <= 1) return 1;
        dp[0] = dp[1]=1;
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
    // space optimizatiobn
    public static int helper4(int n){
        if(n <= 1) return 1;
        int prev=1;
        int prev2=1;

        for(int i=2;i<=n;i++){
            int curr=prev+prev2;
            prev2=prev;
            prev=curr;
        }
        return prev;
    }
    public static void main(String[] args) {
     int n=4;
     int dp[]=new int[n+1];
     Arrays.fill(dp, -1);
    //  System.out.println(helper1(n));
    // System.out.println(helper2(n, dp));
    // System.out.println(helper3(n, dp));
    System.out.println(helper4(n));


    }
}
