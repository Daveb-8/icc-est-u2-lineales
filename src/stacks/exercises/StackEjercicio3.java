package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio3 {

    // metodo que retorna un arreglo y recibe como parametro un arreglo
    // de los elementos agregar en la pila y el numero de eliminaciones (k)
    public int[] run(int[] elementos, int k) {

    System.out.println("-------------------------------------");
    System.out.println("Extraccion de los ultimos k elementos");
    Deque<Integer> pila = new ArrayDeque<>();

    //LOGICA DE PROCESAMIENTO
    // Agregar elementos a la pila
    for (int elemento : elementos) {
        pila.push(elemento);
    }
    
    // compara si k es positivo y si la pila no esta vacia
    if (k <= 0 || pila.isEmpty()) {
        int[] arreglo = new int[0];
        System.out.println(Arrays.toString(arreglo));
        return arreglo;
    }
    /**
     *  Crear una variable para guardar el menor valor entre el
     *  tamanio de la pila y el valor k
     *  Se usa el metodo .min de la clase math para comparar entre ambos
     *  y calcular el minimo
    **/
    int numeroRetiros = Math.min(k, pila.size());
    int[] numRetirados = new int[numeroRetiros];

    // i tiene que ser menor que numeroRetiros. No menor que k para evitar
    // 'out of range' y no = 0; 0 retiros(k) no deberia eliminar ningun elemento
    for (int i = 0; i < numeroRetiros; i++) {
        numRetirados[i] = pila.pop();
    }

    System.out.println(Arrays.toString(numRetirados));
    return numRetirados;
}

}
