class Solution {
    public int characterReplacement(String s, int k) {
        int maxLength = 0;
        int maxF = 0;
        int[] freq = new int[26];

        int start = 0;

        for(int end = 0; end<s.length(); end++){
            freq[s.charAt(end)-'A']++;

            maxF = Math.max(maxF, freq[s.charAt(end)-'A']);

            while((end-start+1)-maxF > k){
                freq[s.charAt(start)-'A']--;
                start++;
            }

            maxLength = Math.max(maxLength, end-start+1);
        }
        return maxLength;
    }
}
