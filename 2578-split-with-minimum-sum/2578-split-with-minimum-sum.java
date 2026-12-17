class Solution {
    public int splitNum(int num) {
        int temp = num;
        int c=0;
        while(temp>0){
            temp=temp/10;
            c++;}
            int a[] = new int[c];
            for(int i=0;i<c;i++){
                a[i]=num%10;
                num=num/10;}
                Arrays.sort(a);
                int num1=0;
                int num2=0;
                int j=0;
                while(j<c){
                    if(j%2==0)
                    num1=num1*10+a[j];
                    else
                    num2=num2*10+a[j];
                    j++;
                }
                return num1+num2;        
    }
}