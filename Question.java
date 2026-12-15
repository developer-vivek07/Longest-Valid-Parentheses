package question;
// Write a program: Given a string containing just the characters '(' and ')', return the length of the longest valid (well-formed) parentheses substring.
// Example 1:Input: s = "(()"Output: 2Explanation: The longest valid parentheses substring is "()".
// Example 2:Input: s = ")()())"Output: 4Explanation: The longest valid parentheses substring is "()()".
// Example 3:Input: s = ""Output: 0
// Constraints:
// 0 <= s.length <= 3 * 104
// s[i] is '(', or ')'.
// Paste the link to your public GitHub repository. Please ensure the repository is public so that our team can access it.

import java.util.*;

public class Question {
  public static int longestValidParentheses(String s){
    Stack<Integer> stack = new Stack<>();
    stack.push(-1);
    int max = 0;
    
    for(int i=0; i<s.length(); i++){
      if(s.charAt(i) == '('){
        stack.push(i);
      }
      else{
        stack.pop();

        if(stack.isEmpty()){
          stack.push(i);
        }
        else{
          max=Math.max (max,i-stack.peek());
                }
      }
    }
    return max;
  }
  public static void main(String[] args) {
    String s = ")()())";
    System.out.println(longestValidParentheses(s));
  }
}
