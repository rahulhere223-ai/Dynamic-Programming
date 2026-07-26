
import java.util.Arrays;

public class fibonacci{

    // recurrence soln
    public static int helper(int n){
        if(n<=1) return n;

        return helper(n-1) + helper(n-2);
    }
    // memoization
    public static int helper2(int dp[],int n){
        if(n<=1) return n;

        if(dp[n] != -1){
            return dp[n];
        }

        return dp[n]=helper2(dp,n-1) + helper2(dp,n-2);
    }
    // Tabulation
    public static int helper3(int dp[],int n){
        dp[0]=0;
        dp[1]=1;

        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }

        return dp[n];
    }
    // space optimization
    public static int helper4(int n){
    int prev=1;
    int prev2=0;

    for(int i=2;i<=n;i++){
        int curr=prev + prev2;
        prev2=prev;
        prev=curr;
    }
       return prev; 
    }
    public static void main(String[] args) {
        int n=5;
        // System.out.println(helper(n));
        int dp[]=new int[n+1];
        Arrays.fill(dp, -1);
        // System.out.println(helper2(dp, n));
        // System.out.println(helper3(dp, n));
        System.out.println(helper4(n));
    }
}