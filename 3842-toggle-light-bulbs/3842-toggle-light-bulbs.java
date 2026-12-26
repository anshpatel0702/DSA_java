class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
      int[] fre=new int[101];
      List<Integer> res=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            fre[bulbs.get(i)]++;
        }
        for(int i=0; i<=100;i++){
            if(fre[i] %2 !=0){
                res.add(i);
            }
        }
      return res;
    }
}