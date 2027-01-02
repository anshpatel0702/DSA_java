class Solution {
    public int secondHighest(String s) {
        int max1=-1;
        int max2=-1;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int ch=c-'0'; 
                if(ch>max1){
                    max2=max1;
                    max1=ch;
                }
               else if(ch>max2 && ch<max1) max2=ch;
            }
        }
        return max2;
    }
}