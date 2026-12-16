class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int l=0;
        int r=0;
        int n=s.length;
        int m=g.length;
        while(l<n && r<m){
            if(g[r]<=s[l]) r++;
            l++;
        }
      return r;
    }
}