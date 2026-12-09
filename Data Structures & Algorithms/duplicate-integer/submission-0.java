class Solution {
    public boolean hasDuplicate(int[] nums) {

        Set<Integer> dup = new HashSet<>();
        for(int num: nums){
            if(!dup.add(num)){
                return true;
            }
        }
      return false;
    }
}
