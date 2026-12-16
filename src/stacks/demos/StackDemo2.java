package stacks.demos;

import java.util.Stack;

public class StackDemo2 {

    public void run() {

        System.out.println("-----------------------------------");
        System.out.println("Inversion del orden de Palabras");

        String textoComparar = "Vi a Jorge ayer ";

        // .strip elimina espacios al incio y al final, pero mantiene 
        // los que se encuentran entre palabras(del medio)
        String limpio = textoComparar.strip();
        if (limpio.isEmpty()) {
            System.out.println("");
            return;
        }
        Stack<String> pila = new Stack<>();

        // uso e .split para dividir las palabras dentro de la variable
        // limpio y crear un arreglo con todas.
        for (String palabra : limpio.split("\\s+")) {
            pila.push(palabra);
        }

        /**  String es inmutable (no se modifican java crea otro String nuevo)
         *  StringBuildere crea un texto vacio que si puede modificarse, agregar
         *  palabras, etc
        **/ 
        StringBuilder invertido = new StringBuilder();

        // mientras la pila no este vacia se repite
        while (!pila.isEmpty()) {

            // si hay por lo menos un palabra se aniade (.append)
            // un espacio antes de la sigueinte palabra
            if (invertido.length() > 0) invertido.append(" ");

            // Se elimina la ultima palabra de la pila y se anadie en 
            // orden primera/segunda... como texto
            invertido.append(pila.pop());
        }
        // .toString para transformar de StringBuilder a String
        System.out.println(invertido.toString());
    }
}

