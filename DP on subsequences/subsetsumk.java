public class subsetsumk{
    public static boolean helper(int idx,int target,int arr[]){
        if(target == 0) return  true;
        if(idx == 0) return  (arr[0] == target);
    
        boolean notake=helper(idx - 1, target, arr);
        boolean take =false;

        if(arr[idx] <= target){
            take=helper(idx-1, target -arr[idx], arr);
        }
        
        return take || notake;

    }
    public static boolean memoization(int idx,int target,int arr[],int dp[][]){
       if(target == 0) return  true;
        if(idx == 0) return  (arr[0] == target);

        if(dp[idx][target] != -1) return dp[idx][target] == 1;
    
        boolean notake=memoization(idx - 1, target, arr,dp);
        boolean take =false;

        if(arr[idx] <= target){
            take=memoization(idx-1, target -arr[idx], arr,dp);
        }
        
        dp[idx][target] = (take || notake) ? 1:0;
        
        return take || notake;
    }
    public static boolean tabulation(int k,int arr[],boolean dp[][]){
        for(int i=0;i<arr.length;i++){
            dp[i][0]=true;
        }
        dp[0][arr[0]]=true;

        for(int i=1;i<arr.length;i++){
            for(int target=1;target<=k;target++){
                boolean notake=dp[i-1][target];
                boolean take=false;
                if(arr[i] <= target) take=dp[i-1][target-arr[i]];

                dp[i][target] = take || notake;
            }
        }
       return dp[arr.length-1][k];
    }
    public static void main(String[] args) {
        int arr[]={2,3,1,1};
        int target=8;
        // int dp[][]=new int[arr.length][target+1];
        // for(int i=0;i<arr.length;i++){
        //     Arrays.fill(dp[i],-1);
        // }
        // System.out.println(memoization(arr.length-1, target, arr,dp));

        boolean dp[][]=new boolean[arr.length][target+1];
        System.out.println(tabulation(target, arr, dp));
        
    }
}