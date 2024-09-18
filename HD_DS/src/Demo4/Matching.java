package Demo4;

import java.util.Stack;

/**
 * @ClassName Matching
 * @Description 括号匹配问题
 * @Author ZJX
 * @Date 2024/9/18 11:51
 * @Version 1.0
 */
public class Matching {
    // 判断算术表达式中的圆括号是否配对
    public boolean isValidParentheses(String s) {
        Stack<Character> stack = new Stack<>();  // 用栈来存储左括号
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '('){
                stack.push(ch);
            } else if (ch == ')'){
                if (stack.isEmpty()){
                    return false;
                }
                stack.pop();
            }
//            忽略其他字符
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Matching matching = new Matching();
        String expression1 = "(1 + 2) * (3 / (4 - 5))";
        String expression2 = "((1 + 2) * (3 / (4 - 5))"; // 少个括号 false;
        String expression3 = "1 + 2 * 3";  // 没有括号
        System.out.println(matching.isValidParentheses(expression1));
        System.out.println(matching.isValidParentheses(expression2));
        System.out.println(matching.isValidParentheses(expression3));
    }
}
