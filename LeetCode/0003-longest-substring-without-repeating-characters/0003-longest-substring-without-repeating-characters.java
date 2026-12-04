import java.util.HashSet;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        int maxlen = 0;
        int i = 0;

        HashSet<Character> set = new HashSet<>();

        for (int j = 0; j < s.length(); j++) {

            // Remove characters until the duplicate is eliminated
            while (set.contains(s.charAt(j))) {
                set.remove(s.charAt(i));
                i++;
            }

            // Add current character
            set.add(s.charAt(j));

            // Calculate maximum substring length
            maxlen = Math.max(maxlen, j - i + 1);
        }

        return maxlen;
    }
}