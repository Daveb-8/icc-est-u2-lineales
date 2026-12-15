package stacks.demos;

import java.util.Stack;

public class StackDemo3 {

    public int run() {

        String expresion = "2453";
        if (expresion.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }
        Stack<Integer> stack = new Stack<>();
        for (String simbolo : expresion.strip().split("\\s+")) {
            if (!simbolo.equals("+") && !simbolo.equals("-")
                    && !simbolo.equals("*") && !simbolo.equals("/")) {
                stack.push(Integer.parseInt(simbolo));
                continue;
            }
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }
            int derecha = stack.pop();
            int izquierda = stack.pop();
            int result;
            switch (simbolo) {
                case "+": result = izquierda + derecha; break;
                case "-": result = izquierda - derecha; break;
                case "*": result = izquierda * derecha; break;
                default:
                    if (derecha == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    result = izquierda / derecha;
            }
            stack.push(result);
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }
        return stack.pop();
    }


}

