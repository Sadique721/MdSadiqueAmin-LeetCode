class Solution {
    public String replaceDigits(String s) {
        // String ko modify karne ke liye StringBuilder ka use karenge
        StringBuilder sb = new StringBuilder(s);
        
        // Loop sirf odd indices par chalega taaki hum digits ko replace kar sakein
        for (int i = 1; i < sb.length(); i += 2) {
            char prevChar = sb.charAt(i - 1); // i-1 par character hai
            char digitChar = sb.charAt(i);     // i par digit character hai ('0'-'9')
            
            // Digit character ko integer value mein convert karke prevChar mein add kar do
            char shiftedChar = (char) (prevChar + (digitChar - '0'));
            
            // StringBuilder mein digit ko shifted character se replace kar do
            sb.setCharAt(i, shiftedChar);
        }
        
        return sb.toString();
    }
}