class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        for(int i=0; i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        int c=0;
        for(int i=0;i<26-k;i++){
            c=c+arr[i];
        }
        return c;
    }
}