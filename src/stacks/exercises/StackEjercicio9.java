package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio9 {

    // Crear dos pilas la principal donde se guardan todos los elementos o remueven 
    // y la pila de minimos donde se guardan los elementos minimos luego de comparacion con el minimo actual
    private Deque<Integer> principal = new ArrayDeque<>();
    private Deque<Integer> minimos = new ArrayDeque<>();


    public void run() {
        System.out.println("-------------------------------------");
        System.out.println("Pila con consulta del mínimo - Complejidad O(1) amortizado");

        escenario1();
        System.out.println("-------------------------------------");
        escenario2();
        System.out.println("-------------------------------------");
        escenarioVacio();
    }

        // LÓGICA DE PROCESAMIENTO (estructura de dos pilas)    
        public void push(int valor) {
            principal.push(valor);

            // Solo entra a a la pila de minimos si está vacía o si el nuevo valor es <= al mínimo actual
            if (minimos.isEmpty() || valor <= minimos.peek()) {
                minimos.push(valor);
            }
        }

        public int pop() {
            if (principal.isEmpty()) {
                throw new IllegalStateException("No se puede hacer pop. La pila está vacía.");
            }

            int valor = principal.pop();

            // Si lo que sacamos era el mínimo actual, también lo quitamos de minimos
            // si ya no existe en el principal no existe en la pila de minimos
            if (!minimos.isEmpty() && valor == minimos.peek()) {
                minimos.pop();
            }

            return valor;
        }

        public int peek() {
            if (principal.isEmpty()) {
                throw new IllegalStateException("La pila está vacía.");
            }
            return principal.peek();
        }

        public int min() {
            if (minimos.isEmpty()) {
                throw new IllegalStateException("No se pudo realizar .min(). La pila está vacía.");
            }
            return minimos.peek();
        }

    // INSTRUCCIONES PARA CADA ESCENARIO
    private void escenario1() {
        System.out.println("push 5, push 2, push 2, pop, min");
        StackEjercicio9 pila = new StackEjercicio9();
        pila.push(5);
        pila.push(2);
        pila.push(2);
        int valorSacar = pila.pop();
        int minimoActual = pila.min();

        System.out.println("pop = " + valorSacar + "; min = " + minimoActual);
    }

    private void escenario2() {
        System.out.println("push 4, push 1, pop, min");
        StackEjercicio9 pila = new StackEjercicio9();
        pila.push(4);
        pila.push(1);
        int valorSacar = pila.pop();
        int minimoActual = pila.min();

        System.out.println("pop = " + valorSacar + "; min = " + minimoActual);
    }

    private void escenarioVacio() {
        System.out.println("Consultar min y pop en pila vacía");
        StackEjercicio9 pila = new StackEjercicio9();

        try {
            pila.min();
        } catch (IllegalStateException e) {
            System.out.println( e.getMessage());
        }

        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}

