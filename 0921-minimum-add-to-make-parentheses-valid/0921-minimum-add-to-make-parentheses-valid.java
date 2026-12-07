class Solution {
    public int minAddToMakeValid(String s) {
        int c=0;
        int neg=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='(') c++;
            else c--;
            if(c<0) {neg++; c=0;} 
        }
        return c+neg;
    }
}