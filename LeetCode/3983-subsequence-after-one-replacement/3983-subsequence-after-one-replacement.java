class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int i0 = 0;
        int i1 = 0;

        for (int j = 0; j < t.length(); j++) {

            char c = t.charAt(j);

            int old0 = i0;
            int old1 = i1;

            // Match without replacement
            if (i0 < s.length() && s.charAt(i0) == c) {
                i0++;
            }

            // Match using at most one replacement
            if (i1 < s.length() && s.charAt(i1) == c) {
                i1 = old1 + 1;
            }

            // Use replacement on the current character
            if (old0 < s.length()) {
                i1 = Math.max(i1, old0 + 1);
            }
        }

        return i1 == s.length();
    }
}