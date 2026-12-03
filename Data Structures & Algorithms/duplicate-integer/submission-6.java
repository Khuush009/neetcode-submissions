class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int i = 0; i<nums.length; i++){
            set.add(nums[i]);
        }
        //System.out.println(nums.length);
        //System.out.println(set.size());
        //nums.length has duplicates that is why the size is not same as set bcz Set doesn't contain duplicate values.
        return nums.length!=set.size();
    }
}