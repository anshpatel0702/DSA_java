class Solution {
    public int minGroups(int[][] intervals) {
    int n=intervals.length;
    int[] arr=new int[n];
    int[] dep=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=intervals[i][0];
        dep[i]=intervals[i][1];
    }
    Arrays.sort(arr);
    Arrays.sort(dep);
    int i=0; int j=0;
    int c=0; int maxc=0;
    while(i<n){
        if(arr[i]<=dep[j]){
            c++;
            i++;
        }
        else{
            c--;
            j++;
        }
        maxc=Math.max(c,maxc);
    }
    return maxc;
}
}