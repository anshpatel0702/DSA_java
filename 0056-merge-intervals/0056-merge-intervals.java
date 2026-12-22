class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        List<int []> merge=new ArrayList<>();

        for(int i=0;i<intervals.length;i++){
            if(merge.isEmpty() || merge.get(merge.size()-1)[1] < intervals[i][0]){
                merge.add( intervals[i]);
            }
            else{
                int last=merge.size()-1;
                merge.get(last)[1]=Math.max(merge.get(last)[1],intervals[i][1]);

            }
        }
       return merge.toArray(new int[merge.size()][]);
    }
}