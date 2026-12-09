class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> lookupMap = new HashMap<>();

        for(int i =0;i<nums.length;i++){
            int lookup = target - nums[i];
             if(lookupMap.containsKey(lookup)){
                return new int[]{lookupMap.get(lookup),i};
             }

             lookupMap.put(nums[i],i);


        }
       return new int[]{-1,-1};        
    }
}
