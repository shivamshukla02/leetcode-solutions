class Solution {
    public boolean checkIfCanBreak(String s1, String s2) {
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int a = 0, b = 0;
        int n = s1.length();
        for (int i = 0; i < n; i++) {
            if (arr1[i] >= arr2[i]) a++;
            if (arr2[i] >= arr1[i]) b++;}
        return a == n || b == n;}}