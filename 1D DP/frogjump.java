import java.util.*;
public class frogjump {
    public static int helper(int idx,int height[]){
        if(idx  == 0) return 0;
        int left=helper(idx - 1, height) + Math.abs(height[idx] - height[idx-1]);
        int right=Integer.MAX_VALUE;
        if(idx > 1) right=helper(idx -2,height) + Math.abs(height[idx] - height[idx -2]);

        return Math.min(left,right);
    }
    public static int helper2(int idx,int height[],int dp[]){
        if(idx == 0) return 0;

        if(dp[idx] != -1){
            return dp[idx];
        }
        int left=helper2(idx-1, height, dp) + Math.abs(height[idx] - height[idx - 1]);
        int right=Integer.MAX_VALUE;
        if(idx > 1) right=helper2(idx-2, height,dp) + Math.abs(height[idx] - height[idx -2]);

        return dp[idx] =Math.min(left, right);
    }
    public static void main(String[] args) {
        int height[]={30,10,60,10,60,50};
        int dp[]=new int[height.length+1];
        Arrays.fill(dp,-1);
        System.out.println(helper(height.length-1, height));
        System.out.println(helper2(height.length-1, height, dp));
        
    }
}
