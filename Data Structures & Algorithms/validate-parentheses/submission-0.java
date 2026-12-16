class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> openClose = new HashMap<>();

        // for each open add matching close one
        openClose.put(')', '(');
        openClose.put('}', '{');
        openClose.put(']', '[');

        for(int i = 0; i < s.length(); i++) {
            Character peekThrough = s.charAt(i);
            if (openClose.containsKey(peekThrough)) {
                if (!stack.isEmpty() && openClose.get(peekThrough) == stack.peek()) {
                    stack.pop();
                } else {
                    return false;
                }
            } else {
                stack.push(peekThrough);
            }
        }
        return stack.size() == 0;
    }
}
