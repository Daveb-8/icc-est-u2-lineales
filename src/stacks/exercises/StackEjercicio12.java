package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio12 {

    public void run() {
        System.out.println("-------------------------------------");
        System.out.println("Colisión de objetos con pila");

        escenario("[5, 10, -5]", new int[]{5, 10, -5});
        System.out.println("-------------------------------------");
        escenario("[8, -8]", new int[]{8, -8});
        System.out.println("-------------------------------------");
        escenario("[10, 2, -5]", new int[]{10, 2, -5});
        System.out.println("-------------------------------------");
        escenario("[-2, 3]", new int[]{-2, 3});
    }

    // LÓGICA DE PROCESAMIENTO
    private int[] colisiones(int[] objetos) {
        if (objetos == null || objetos.length == 0) {

            return new int[0];
        }

        Deque<Integer> pila = new ArrayDeque<>();

        for (int actual : objetos) {
            validarObjeto(actual);
            boolean sobrevivio = true;

            // Solo hay colisión cuando el ultimo va a la derecha (> 0) y el 'actual' va a la izquierda (< 0)
            while (sobrevivio && !pila.isEmpty() && pila.peek() > 0 && actual < 0) {
                int ultimo = pila.peek();
                
                // uso del metodo .abs e la clase Math para comparar los valores abslutos de los objetos 
                // y determinar cual es el mayor
                int tamanoObjUltimo = Math.abs(ultimo);
                int tamanioObjActual = Math.abs(actual);

                if (tamanoObjUltimo < tamanioObjActual) {
                    // El ultimo de la pila explota y el objeto 'actual' sigue avanzando hacia la izquierda
                    pila.pop();
                } else if (tamanoObjUltimo == tamanioObjActual) {
                    // Ambos tienen igual tamaño: ambos desaparecen
                    pila.pop();
                    sobrevivio = false;
                } else {
                    // El ultimo es más grande. El objeto 'actual' desaparece y la pila sigue igual
                    sobrevivio = false;
                }
            }

            if (sobrevivio) {
                pila.push(actual);
            }
        }

        // Como ArrayDeque inserta/saca desde el ultimo, llenamos el arreglo desde el final
        // para conservar el orden original de izquierda a derecha
        int[] resultado = new int[pila.size()];
        for (int i = resultado.length - 1; i >= 0; i--) {
            resultado[i] = pila.pop();
        }
        System.out.println(Arrays.toString(resultado));
        return resultado;
    }

    private void validarObjeto(int valor) {
        int mag = Math.abs(valor);
        if (valor == 0 || mag < 1 || mag > 1000) {
            throw new IllegalArgumentException("Magnitud fuera de rango (1..1000) o valor nulo: " + valor);
        }
    }

    // INSTRUCCIONES PARA CADA ESCENARIO
    private void escenario(String etiqueta, int[] entrada) {
        int[] salida = colisiones(entrada);
        System.out.println("Entrada: " + etiqueta + " -> Salida: " + Arrays.toString(salida));
    }

}
