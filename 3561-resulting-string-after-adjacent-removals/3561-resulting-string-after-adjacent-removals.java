class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            int len = sb.length();
            
            if (len > 0 && isConsecutive(sb.charAt(len - 1), c)) {
                // Pair match hua, stack top remove kar do
                sb.deleteCharAt(len - 1);
            } else {
                // Pair match nahi hua, current character add kar do
                sb.append(c);
            }
        }
        
        return sb.toString();
    }
    
    // Circular alphabet consecutive check helper method
    private boolean isConsecutive(char c1, char c2) {
        int diff = Math.abs(c1 - c2);
        return diff == 1 || diff == 25;
    }
}