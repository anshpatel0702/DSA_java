class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> ans= new ArrayList<>();
      int l=nums.length;
      int sub=1<<l;
      for(int n=0;n<sub;n++){
          List<Integer> list= new ArrayList<>();
          for(int i=0;i<l;i++){
            if((n&(1<<i)) !=0) list.add(nums[i]);
          }
          ans.add(list);
      }
     return ans; 
    }
}