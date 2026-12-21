class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;
        int c = 0;
        int front = 0;
        int back = 0;

        int f = 1;
        int b = 1;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (nums[i] > max) max = nums[i];
            if (nums[i] < min) min = nums[i];}

        for (int i = 0; i < n; i++) {
            front++;
            if (nums[i] == max) c++;
            else if (nums[i] == min) c++;
            if (c == 2) {
                break;}}

        c = 0;
        for (int i = n - 1; i >= 0; i--) {
            back++;
            if (nums[i] == max) c++;
            else if (nums[i] == min) c++;
            if (c == 2) {
                break;}}

        for (int i = 0; i < n; i++) {
            if (nums[i] == max || nums[i] == min) {
                break;
            } else f++;}

        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] == max || nums[i] == min) {
                break;
            } else b++;}

        int d = f + b;
        
        return Math.min(front, Math.min(back, d));}}