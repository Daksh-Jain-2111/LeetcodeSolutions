class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (stack.length() > 0) {

                char top = stack.charAt(stack.length() - 1);

                if (Math.abs(ch - top) == 1 ||
                    Math.abs(ch - top) == 25) {

                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}
