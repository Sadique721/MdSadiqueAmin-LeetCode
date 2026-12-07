class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int bucketCount = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Agar yeh hamster already left side ki bucket ('B') se fed hai, toh skip karo
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Preference 1: Right side (i + 1) par bucket rakho
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    bucketCount++;
                } 
                // Preference 2: Left side (i - 1) par bucket rakho
                else if (i - 1 >= 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    bucketCount++;
                } 
                // Preference 3: Dono side jagah nahi hai -> Impossible
                else {
                    return -1;
                }
            }
        }

        return bucketCount;
    }
}