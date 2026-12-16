package stacks.demos;

import java.util.Stack;

public class StackDemo3 {

    public void run() {

        System.out.println("-----------------------------------");
        System.out.println("Evaluacion de expresiones posfijas");

        // opraciones posfijas donde los operadores mat van despues de 
        // los numeros 
        String expresion = "3 4 + 2 *";
        if (expresion.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }
        Stack<Integer> stack = new Stack<>();
        for (String simbolo : expresion.strip().split("\\s+")) {

            //Evaluar si el simbolo no es ninguno de los 4 operadores matematicos
            // Si no lo es (es un numero) lo agrega a la pila sin antes transformar a 
            // Integer porque un stack no pudee guardar primitivos.
            if (!simbolo.equals("+") && !simbolo.equals("-")
                    && !simbolo.equals("*") && !simbolo.equals("/")) {
                stack.push(Integer.parseInt(simbolo));
                continue;
            }
            // evalua si hay por lo menos dos numeros para realizar la operacion
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }
            int derecha = stack.pop();
            int izquierda = stack.pop();
            int resultado;
            switch (simbolo) {
                case "+": resultado = izquierda + derecha; 
                break;
                case "-": resultado = izquierda - derecha; 
                break;
                case "*": resultado = izquierda * derecha;
                break;
                default:
                    if (derecha == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    resultado = izquierda / derecha;
            }
            stack.push(resultado);
        }
        // Si hay numeros sobrantes que no entraron en una operacion
        // el resultado (un solo nuemro) no es posible entonces hay error
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }
        System.out.println(stack.pop());
    }


}

