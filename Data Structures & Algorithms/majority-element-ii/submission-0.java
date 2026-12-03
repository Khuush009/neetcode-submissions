class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();

        for(int n : nums){
            count.put(n, count.getOrDefault(n, 0) +1);
        }

        List<Integer> res = new ArrayList<>();
        for(int key : count.keySet()){
            if(count.get(key) > nums.length/3){
                res.add(key);
            }
        }
        return res;
    }
}