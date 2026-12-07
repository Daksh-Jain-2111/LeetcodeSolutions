class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // Check if already fed from left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prioritize placing bucket on right
                else if (i < n - 1 && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise, place bucket on left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // Impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
