class Solution {
    public String largestOddNumber(String num) {
        int c = -1;
        for (int i = 0; i < num.length(); i++) {
            int d = num.charAt(i) - '0';
            if (d % 2 != 0) c = i;
        }
        if (c == -1) return "";
        return num.substring(0, c + 1);
    }
}