class Solution {
    public String maximumXor(String s, String t) {
        int a = 0; 
        int b = 0;
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) == '0') a++;
            else b++;}
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                if (b > 0) {
                    ans.append('1');
                    b--;} 
                else {
                    ans.append('0');
                    a--;}} 
            else {
                if (a > 0) {
                    ans.append('0');
                    a--;} 
                else {
                    ans.append('1');
                    b--;}}}
        StringBuilder xoor = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - '0';
            int d = ans.charAt(i) - '0';
            xoor.append(c ^ d);}
        return xoor.toString();}}