package stacks.demos;

import java.util.Stack;

public class StackDemo2 {

    public String run() {

        String textoComparar = "papa";
        String clean = textoComparar.strip();
        if (clean.isEmpty()) {
            return "";
        }
        Stack<String> pila = new Stack<>();
        for (String palabra : clean.split("\\s+")) {
            pila.push(palabra);
        }

        StringBuilder result = new StringBuilder();
        while (!pila.isEmpty()) {
            if (result.length() > 0) result.append(" ");
            result.append(pila.pop());
        }
        return result.toString();
    }
}

