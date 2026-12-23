import java.util.Arrays;

class Solution {
    public int maximumScore(int a, int b, int c) {
        int[] piles = {a, b, c};
        Arrays.sort(piles);
        int x = piles[0];
        int y = piles[1];
        int z = piles[2];

        return Math.min(x + y, (x + y + z) / 2);
    }
}