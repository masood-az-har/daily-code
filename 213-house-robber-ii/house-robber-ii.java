class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }else if(n == 2){
            return Math.max(nums[0],nums[1]);
        }

        return Math.max(solve(nums,0,n-2),solve(nums,1,n-1));
    }
    public static int solve(int [] arr, int start, int end){
        int dp[] = new int[arr.length];
        dp[start] = arr[start];
        dp[start+1] = Math.max(arr[start],arr[start+1]);

        for(int i=start+2;i<=end;i++){
            dp[i] = Math.max(dp[i-1],arr[i] + dp[i-2]);
        }

        return dp[end];
    }
}