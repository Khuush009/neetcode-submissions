class Solution {
    public boolean hasDuplicate(int[] nums) {
        int len = nums.length;
        //int total = (len*(len+1))/2;
        //int sum = 0;

        for(int i=0; i<len; i++){
            for(int j = i+1; j<len; j++){
                if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }
}
