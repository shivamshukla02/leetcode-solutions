class Solution {
    public int passwordStrength(String password) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < password.length(); i++) {
            String currentChar = String.valueOf(password.charAt(i));
            if (result.indexOf(currentChar) == -1) {
                result.append(currentChar);}}
        int c=0;
        for(int i=0;i<result.length();i++){
            if(result.charAt(i)>='a' && result.charAt(i)<='z') c+=1;
            else if(result.charAt(i)>='A' && result.charAt(i)<='Z') c+=2;
            else if(result.charAt(i)>='0' && result.charAt(i)<='9') c+=3;
            else c+=5;
        }
        return c;
    }
}