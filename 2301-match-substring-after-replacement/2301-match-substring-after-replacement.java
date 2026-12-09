import java.util.HashSet;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Fast lookup ke liye ek set banate hain jisme valid pairs store honge: "oldi->newi"
        boolean[][] canReplace = new boolean[128][128];
        
        // Har character khud se toh match ho hi sakta hai
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
        // Mappings ko lookup table mein daal do
        for (char[] m : mappings) {
            char oldChar = m[0];
            char newChar = m[1];
            canReplace[oldChar][newChar] = true;
        }
        
        int sLen = s.length();
        int subLen = sub.length();
        
        // s mein har possible starting index se check karo
        for (int i = 0; i <= sLen - subLen; i++) {
            boolean matched = true;
            
            for (int j = 0; j < subLen; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                // Agar characters match nahi karte aur replacement bhi possible nahi hai
                if (!canReplace[subChar][sChar]) {
                    matched = false;
                    break;
                }
            }
            
            if (matched) {
                return true;
            }
        }
        
        return false;
    }
}