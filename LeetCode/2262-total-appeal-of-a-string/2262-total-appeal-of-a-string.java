import java.util.*;

class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long current = 0;
        long ans = 0;

        for (int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';

            current += i - last[ch];

            ans += current;

            last[ch] = i;
        }

        return ans;
    }
}