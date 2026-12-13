class Solution {
    public String replaceDigits(String s) {
        char arr[]=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            int ch=arr[i-1]-'0';
            arr[i]=(char)(ch+arr[i]); 
         }
         return new String(arr);
    }
}