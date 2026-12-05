class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded_string = new StringBuilder();

        for(String s : strs){
            //encoded_string = encoded_string+s.length()+"#"+s;
            encoded_string.append(s.length()).append("#").append(s);
        }

        return encoded_string.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedString = new ArrayList<>();
        
        int i = 0;
        
        while(i < str.length()){
            int j = i;

            while(str.charAt(j) != '#'){
                j++;
            }

            int lenOfStr = Integer.parseInt(str.substring(i,j));
            
            j++;

            String word = str.substring(j, j+lenOfStr);

            decodedString.add(word);

            //move to the next encoded string
            i = j+lenOfStr;

        }
        return decodedString;
    }
}
