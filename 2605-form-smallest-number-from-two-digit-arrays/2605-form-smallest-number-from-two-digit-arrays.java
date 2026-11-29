class Solution {
    public int minNumber(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    return nums1[i];}}}
        int min1 = nums1[0];
        int min2 = nums2[0];
        return Math.min(min1, min2) * 10 + Math.max(min1, min2);}}