class Solution {
    public int[][] divideArray(int[] nums, int k) {
        Arrays.sort(nums);
        int l = nums.length;
        int n = l / 3;
        int[][] ans = new int[n][3];
        int b = 0;
        for (int i = 0; i < n; i++) {
            if (nums[b + 2] - nums[b] > k) {
                return new int[0][0];}
            for (int j = 0; j < 3; j++) {
                ans[i][j] = nums[b++];}}
        return ans;}}