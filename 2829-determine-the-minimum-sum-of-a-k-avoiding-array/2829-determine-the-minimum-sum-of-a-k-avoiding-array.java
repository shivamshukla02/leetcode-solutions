class Solution {
    public int minimumSum(int n, int k) {
        int t = 1;
        int m = 0;
        int sum = 0;
        List<Integer> list = new ArrayList<>();

        while (m < n) {
            if (!list.contains(k - t)) {
                list.add(t);
                sum += t;
                m++;
            }
            t++;
        }

        return sum;
    }
}