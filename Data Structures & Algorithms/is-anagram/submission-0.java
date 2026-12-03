class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        char[] tempS = s.toCharArray();
        char[] tempT = t.toCharArray();

        Arrays.sort(tempS);
        Arrays.sort(tempT);

        return Arrays.equals(tempS, tempT);
    }
}
