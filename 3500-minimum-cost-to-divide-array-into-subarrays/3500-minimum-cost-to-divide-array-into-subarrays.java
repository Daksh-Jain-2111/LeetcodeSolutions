import java.util.*;
import java.math.*;

class Solution {

    class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long eval(long x) {
            return m * x + b;
        }
    }

    boolean redundant(Line a, Line b, Line c) {

        BigInteger x1 = BigInteger.valueOf(b.b - a.b)
                .multiply(BigInteger.valueOf(b.m - c.m));

        BigInteger x2 = BigInteger.valueOf(c.b - b.b)
                .multiply(BigInteger.valueOf(a.m - b.m));

        return x1.compareTo(x2) >= 0;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] ps = new long[n + 1];
        long[] cs = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            ps[i] = ps[i - 1] + nums[i - 1];
            cs[i] = cs[i - 1] + cost[i - 1];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int groups = 1; groups <= n; groups++) {

            long[] curr = new long[n + 1];

            Arrays.fill(curr, INF);

            Deque<Line> dq = new ArrayDeque<>();

            for (int r = groups; r <= n; r++) {

                // Add a possible previous partition.
                int j = r - 1;

                if (prev[j] != INF) {

                    Line line = new Line(
                        -cs[j],
                        prev[j]
                    );

                    while (dq.size() >= 2) {

                        Line a = dq.peekLast();
                        Line b = line;

                        // Check redundancy separately below.
                        break;
                    }

                    while (dq.size() >= 2) {

                        Line c = dq.removeLast();
                        Line b = dq.peekLast();

                        if (redundant(b, c, line)) {
                            continue;
                        }

                        dq.addLast(c);
                        break;
                    }

                    dq.addLast(line);
                }

                long x = ps[r] + (long) k * groups;

                // Query minimum line.
                while (dq.size() >= 2 &&
                       dq.peekFirst().eval(x) >=
                       dq.toArray(new Line[0])[1].eval(x)) {

                    dq.removeFirst();
                }

                if (!dq.isEmpty()) {

                    curr[r] = ps[r] * cs[r]
                            + (long) k * groups * cs[r]
                            + dq.peekFirst().eval(x);
                }
            }

            answer = Math.min(answer, curr[n]);

            prev = curr;
        }

        return answer;
    }
}