class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();

        int[] result = new int[k];

        for(int i = 0; i<nums.length; i++){
            freq.put(nums[i], freq.getOrDefault(nums[i],0)+1);
        }

       List<Map.Entry<Integer, Integer>> entry = new ArrayList<>(freq.entrySet());

       entry.sort(Comparator.comparingInt(Map.Entry<Integer, Integer>::getValue).reversed());

        for(int i = 0; i<k; i++){
            result[i] = entry.get(i).getKey();
        }
        return result;
    }
}
