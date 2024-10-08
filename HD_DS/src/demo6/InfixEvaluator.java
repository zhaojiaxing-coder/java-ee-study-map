package demo6;

import java.util.Stack;

public class InfixEvaluator {

    // 直接计算中缀表达式
    public static double evaluateInfix(String expression) throws ArithmeticException {
        Stack<Double> operandStack = new Stack<>();
        Stack<Character> operatorStack = new Stack<>();

        char[] tokens = expression.toCharArray();

        for (int i = 0; i < tokens.length; i++) {
            char token = tokens[i];

            // 跳过空格
            if (token == ' ') continue;

            // 如果是数字或小数点，读取完整数字
            if (Character.isDigit(token) || token == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < tokens.length && (Character.isDigit(tokens[i]) || tokens[i] == '.')) {
                    sb.append(tokens[i]);
                    i++;
                }
                i--; // 回退一位
                operandStack.push(Double.parseDouble(sb.toString()));
            }
            // 如果是左括号，压入栈
            else if (token == '(') {
                operatorStack.push(token);
            }
            // 如果是右括号，依次计算直到遇到左括号
            else if (token == ')') {
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    processStacks(operandStack, operatorStack);
                }
                operatorStack.pop(); // 弹出左括号
            }
            // 如果是操作符
            else if (ExpressionEvaluator.isOperator(token)) {
                while (!operatorStack.isEmpty() && precedence(operatorStack.peek()) >= precedence(token)) {
                    processStacks(operandStack, operatorStack);
                }
                operatorStack.push(token);
            }
        }

        // 处理剩余的操作符
        while (!operatorStack.isEmpty()) {
            processStacks(operandStack, operatorStack);
        }

        return operandStack.pop();
    }

    // 处理栈中的操作符和操作数
    private static void processStacks(Stack<Double> operandStack, Stack<Character> operatorStack) throws ArithmeticException {
        double val2 = operandStack.pop();
        double val1 = operandStack.pop();
        char op = operatorStack.pop();

        switch (op) {
            case '+':
                operandStack.push(val1 + val2);
                break;
            case '-':
                operandStack.push(val1 - val2);
                break;
            case '*':
                operandStack.push(val1 * val2);
                break;
            case '/':
                // 处理除零情况
                if (val2 == 0) {
                    throw new ArithmeticException("除数不能为零");
                }
                operandStack.push(val1 / val2);
                break;
        }
    }

    // 运算符优先级
    private static int precedence(char op) {
        if (op == '(') return 0; // '(' 优先级最低
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return -1;
    }
}
