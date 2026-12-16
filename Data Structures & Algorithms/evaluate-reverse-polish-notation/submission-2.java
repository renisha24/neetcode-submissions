class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {

            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int val1 = stack.removeFirst();
                int val2 = stack.removeFirst();
                if (token.equals("+")) {
                    stack.addFirst(val2 + val1);
                } else if (token.equals("-")) {
                    stack.addFirst(val2 - val1);
                } else if (token.equals("*")) {
                    stack.addFirst(val2 * val1);
                } else {
                    stack.addFirst(val2 / val1);
                }
            } else {
                stack.addFirst(Integer.parseInt(token));
            }
        }
        return stack.removeFirst();
    }
}