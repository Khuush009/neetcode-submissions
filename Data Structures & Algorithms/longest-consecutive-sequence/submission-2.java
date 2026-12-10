class Solution {
    public int longestConsecutive(int[] nums) {
        //int sortedArr = sort(nums);
        if(nums.length == 0){
            return 0;
        }
        Arrays.sort(nums);
        int longest = 1;
        int currLongest = 1;

        for(int i = 0; i<nums.length-1; i++){

            if(nums[i] == nums[i+1]){
                continue;
            }
            
            if(nums[i] == nums[i+1]-1){
                currLongest++;
            }else{
                longest = Math.max(currLongest, longest);
                currLongest = 1;
            }
            longest = Math.max(currLongest, longest);
        }
        return longest;
    }
}
