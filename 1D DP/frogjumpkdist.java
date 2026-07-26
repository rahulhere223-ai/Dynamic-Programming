import java.util.*;
public class frogjumpkdist {
    public static int recursion(int idx,int height[],int k){
        if(idx == 0) return 0;

        int minvalue=Integer.MAX_VALUE;

        for(int j=1;j<=k;j++){
            if(idx - j >= 0){
                int jumps=recursion(idx-j, height, k) + Math.abs(height[idx] - height[idx - j]);
                minvalue=Math.min(minvalue, jumps);
            }
        }
        return minvalue;
    }
    public static int recursion2(int idx,int height[],int k,int dp[]){
        if(idx == 0) return 0;

        if(dp[idx] != -1){
            return dp[idx];
        }

        int minvalue=Integer.MAX_VALUE;

        for(int j=1;j<=k;j++){
            if(idx - j >= 0){
                int jumps=recursion2(idx-j, height, k,dp) + Math.abs(height[idx] - height[idx - j]);
                minvalue=Math.min(minvalue, jumps);
            }
        }
        return dp[idx]= minvalue;
    }    
    public static void main(String[] args) {
        int height[]={10,20,30,10};
        int k=2;
        int dp[]=new int[height.length+1];
        Arrays.fill(dp, -1);
        System.out.println(recursion(height.length-1, height, k));
        System.out.println(recursion2(height.length-1, height, k, dp));

    }
}
