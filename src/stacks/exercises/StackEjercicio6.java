package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {

    public void run() {
        System.out.println("-------------------------------------");
        System.out.println("Copia independiente de una pila");

        escenario1();
        System.out.println("-------------------------------------");
        escenarioVacia();
        System.out.println("-------------------------------------");
        escenarioValoresDuplicados();
    }

    // LOGICA DE PROCESAMIENTO
    public Deque<Integer> copiarPila(Deque<Integer> original) {
        Deque<Integer> temporal = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        // elimina y "mueve" cada uno de los elementos e la pila
        // original hacia una pila temporal inviertiendo el orden
        while (!original.isEmpty()) {
            temporal.push(original.pop());
        }

        // elimina y "mueve" cada uno de los elementos de la pila temporal
        // hacia la pila original y la pila copia, restaurando el orden original
        // por principio de los Stacks (LIFO)
        while (!temporal.isEmpty()) {
            int elemento = temporal.pop();
            original.push(elemento);
            copia.push(elemento);
        }

        return copia;
    }

    // metodo privado para que solo se lo llame dentro de la clase y no desde afuera
    private Deque<Integer> crearPila(int[] elementos) {
        Deque<Integer> pila = new ArrayDeque<>();

        for (int i = 0; i < elementos.length; i++) {
            pila.push(elementos[i]);
        }

        return pila;
    }
    
    // INSTRUCCIONES PARA CADA ESCENARIO
    private void escenario1() {
        System.out.println("Entrada: [1, 2, 3]");
        Deque<Integer> original = crearPila(new int[]{1, 2, 3});
        Deque<Integer> copia = copiarPila(original);
        imprimirResultado(original, copia);
    }

    private void escenarioVacia() {
        System.out.println("Entrada: []");
        Deque<Integer> original = new ArrayDeque<>();
        Deque<Integer> copia = copiarPila(original);
        imprimirResultado(original, copia);
    }

    private void escenarioValoresDuplicados() {
        System.out.println("Entrada: [5, 5]");
        Deque<Integer> original = crearPila(new int[]{5, 5});
        Deque<Integer> copia = copiarPila(original);
        imprimirResultado(original, copia);
    }

    private void imprimirResultado(Deque<Integer> original, Deque<Integer> copia) {

        // el ToString de la clase ArrayDeque devuelve los elementos en el orden en que fueron agregados
        System.out.println("Original: " + original + " y Copia: " + copia);
    }
}
