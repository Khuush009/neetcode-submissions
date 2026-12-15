class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for(int num:nums){
            numSet.add(num);
        }
        int longest = 0;

        for(int i : numSet){
            if(!numSet.contains(i-1)){
                int len = 1;
                while(numSet.contains(i+len)){
                    len++;
                }
                longest = Math.max(longest, len);
            }
        }
        return longest;
    }
}
