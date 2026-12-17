package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio10 {

    public void run() {
        System.out.println("-------------------------------------");
        System.out.println("Ordenamiento mediante pilas . Complejidad en el Peor caso: O(n^2))");

        escenario1();
        System.out.println("-------------------------------------");
        escenario2();
        System.out.println("-------------------------------------");
        escenarioVacia();
    }

    // LÓGICA DE PROCESAMIENTO
    private void ordenarPila(Deque<Integer> pila) {
        if (pila == null || pila.size() <= 1) {
            return;
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();

        //   Dejamos en la pila 'auxiliar' los elementos ordenados de menor a mayor desde la base al tope
        //    (el mayor queda en el tope de 'auxiliar')
        while (!pila.isEmpty()) {
            int actual = pila.pop(); // variable escalar

            // '>' (y no '>=') para conservar duplicados y no remover los elementos iguales
            while (!auxiliar.isEmpty() && auxiliar.peek() > actual) {
                pila.push(auxiliar.pop());
            }

            auxiliar.push(actual);
        }

        // Al pasar todo de vuelta a pila principal, se invierte el orden,
        // entonces el menor elemento queda en el tope
        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }
    }


    // INSTRUCCIONES PARA CADA ESCENARIO
    private void escenario1() {
        System.out.println("[3, 1, 4, 2] -> esperado: 1, 2, 3, 4");
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(3);
        pila.push(1);
        pila.push(4);
        pila.push(2); // tope actual

        ordenarPila(pila);
        System.out.println("Orden de extracción final: " + pila);
    }

    private void escenario2() {
        System.out.println(" [2, -1, 2] -> esperado: -1, 2, 2");
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(2);
        pila.push(-1);
        pila.push(2); // tope actual

        ordenarPila(pila);
        System.out.println("Orden de extracción final: " + pila);
    }

    private void escenarioVacia() {
        System.out.println("[] -> esperado: Sin elementos");
        Deque<Integer> pila = new ArrayDeque<>();

        ordenarPila(pila);
        System.out.println("Orden de extracción final: " + (pila.isEmpty() ? "Sin elementos" : pila));
    }

}
