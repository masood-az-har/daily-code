class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
     return Math.max(solve(nums,firstLen,secondLen),solve(nums,secondLen,firstLen));   
    }

    public static int solve(int [] nums, int firstLen, int secondLen){
        int prefix[] = new int[nums.length+1];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = prefix[i-1]+nums[i-1];
        }

        int max = 0;
        int bestLeft  = 0;
        for(int r=firstLen;r+secondLen<prefix.length;r++){
            int leftSum = prefix[r]-prefix[r-firstLen];
            int rightSum = prefix[r+secondLen]-prefix[r];
            bestLeft = Math.max(bestLeft,leftSum);
            max = Math.max(max,rightSum + bestLeft);
        }
        return max;
    }
}