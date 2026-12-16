package stacks.demos;

import java.util.Stack;

public class StackDemo1 {

    public void run() {

        System.out.println("-----------------------------------");
        System.out.println("Validacion de Delimitadores");
        String abiertos = "{[(";
        String cerrados = "}])";
        String textoComparado = "{()()}";
        Stack<Character> pila = new Stack<>();
        boolean correcto = true;
        for(char ch : textoComparado.toCharArray()) {
             if (abiertos.indexOf(ch) >= 0) {
                     pila.push(ch);
            } else if (cerrados.indexOf(ch) >= 0) {
                int tipo = cerrados.indexOf(ch);
                if (pila.isEmpty() || pila.pop() != abiertos.charAt(tipo)) {
                    System.out.println("Incorrecto");
                    correcto = false;
                }
            }
        } 
        if (correcto)
            if (pila.isEmpty()) {
                System.out.println("Es correcto");
            } else {
                System.out.println("Es incorrecto");
            }                   
    }

}
