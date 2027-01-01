/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;
        
        while (low < high) {
            // Integer overflow se bachne ka safest formula
            int mid = low + (high - low) / 2;
            
            if (isBadVersion(mid)) {
                // Agar mid bad version hai, toh pehla bad version left side mein ho sakta hai
                high = mid;
            } else {
                // Agar mid bad nahi hai, toh first bad version right side mein hoga
                low = mid + 1;
            }
        }
        
        // low aur high jab meet karenge, wahi first bad version hoga
        return low;
    }
}