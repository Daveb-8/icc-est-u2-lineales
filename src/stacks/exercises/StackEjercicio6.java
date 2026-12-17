package stacks.exercises;

import java.util.Stack;

public class StackEjercicio6 {

    public void run() {
        System.out.println("-------------------------------------");
        System.out.println("Copia independiente de una pila");

        escenario1();
        System.out.println("-------------------------------------");
        escenarioVacia();
        System.out.println("-------------------------------------");
        escenarioDuplicados();
    }


    public Stack<Integer> copiarPila(Stack<Integer> original) {
        Stack<Integer> temporal = new Stack<>();
        Stack<Integer> copia = new Stack<>();

        while (!original.isEmpty()) {
            temporal.push(original.pop());
        }

        while (!temporal.isEmpty()) {
            int elemento = temporal.pop();
            original.push(elemento);
            copia.push(elemento);
        }

        return copia;
    }

    private Stack<Integer> crearPilaCon(int... elementos) {
        Stack<Integer> pila = new Stack<>();

        for (int i = 0; i < elementos.length; i++) {
            pila.push(elementos[i]);
        }

        return pila;
    }

    private void escenario1() {
        System.out.println("Entrada: [1, 2, 3]");
        Stack<Integer> original = crearPilaCon(1, 2, 3);
        Stack<Integer> copia = copiarPila(original);
    }

    private void escenarioVacia() {
        System.out.println("Entrada: []");
        Stack<Integer> original = new Stack<>();
        Stack<Integer> copia = copiarPila(original);
    
    }

    private void escenarioDuplicados() {
        System.out.println("Entrada: [5, 5]");
        Stack<Integer> original = crearPilaCon(5, 5);
        Stack<Integer> copia = copiarPila(original);

    }
    
}
