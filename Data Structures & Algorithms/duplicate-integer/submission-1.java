class Solution {
    public boolean hasDuplicate(int[] nums) {
        if(nums == null ||  nums.length == 0){
            return  false;
        }
       HashSet<Integer> dupSet = new HashSet<>();

        for( int i : nums){
            if(!dupSet.add(i)){
                return  true;
            }
        }
     return  false;
    }
}
