class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i=1; i<=n; i++) {
            sum = sum+i;
        }
        int s = 0;
        for(int i=0; i<n; i++) {
            s = s+nums[i];
        }

        return sum-s;
        
    }
}