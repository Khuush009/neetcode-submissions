class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] sArray = new int[26];
        
        for(char c : s.toCharArray()){
            sArray[c-'a']++; 
        }

        for(char c : t.toCharArray()){
            sArray[c-'a']--; 
        }

        for(int count : sArray){
            if(count != 0){
                return false;
            }
        }
        return true;

    }
}
