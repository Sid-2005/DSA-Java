/**
 * Problem: 20. Valid Parentheses
 * Approach: Stack (ArrayDeque) - Push Expected Closing Bracket
 * Time Complexity: O(N) - Single pass through the string.
 * Space Complexity: O(N) - Worst case all opening brackets are pushed to the stack.
 */

package LeetCode.stacks;
import java.util.ArrayDeque;
import java.util.Deque;

class Solution_20 {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != c) {
                return false;
            }
        }
        return stack.isEmpty();
    }
}
