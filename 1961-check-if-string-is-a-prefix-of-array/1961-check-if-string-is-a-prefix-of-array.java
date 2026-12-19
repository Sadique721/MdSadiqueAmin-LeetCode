class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // Check karo agar current concatenated string s ke barabar ho gayi hai
            String currentStr = sb.toString();
            if (currentStr.equals(s)) {
                return true;
            }
            
            // Agar length s se badi ho gayi, toh aage check karne ka koi fayda nahi
            if (currentStr.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}