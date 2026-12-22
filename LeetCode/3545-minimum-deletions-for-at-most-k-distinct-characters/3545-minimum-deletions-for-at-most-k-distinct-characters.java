class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count character frequencies
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Sort frequencies
        Arrays.sort(freq);

        int deletions = 0;
        int distinct = 0;

        // Count distinct characters
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        // Remove least frequent characters
        for (int i = 0; i < 26 && distinct > k; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                distinct--;
            }
        }

        return deletions;
    }
}