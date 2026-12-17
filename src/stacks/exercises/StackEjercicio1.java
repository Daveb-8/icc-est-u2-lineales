package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {

    /** 
     *  al crear un metdo con paramteros existe limitacion de un caso por metodo
     *  se arregla utilizando arreglos para que en el mismo metodo run se pueda usar
     * varias opciones.
     * De igual manera, se agrega atributos que representen cada opcion de metodo 
     *  (peek, pop, push) para que puedan ser usados en el mismo metodo run
    **/ 
    private int peek = 1;
    private int push = 2;
    private int pop = 3;
    private int size = 4;

    private Deque<Integer> pila = new ArrayDeque<>();

    public void run(int[] opcion, Integer[] valor) {
        System.out.println("-------------------------------------");
        System.out.println("Registro de numeros");
        int contador = 0;

        //Instanciar objeto con StringBuilder para tener un solo texto de salida y no multiples lineas de salida
        // Al ser StringBuilde mutable y n inmutable como String y tiene metodos para agregar expresiones sencillo
        StringBuilder salida = new StringBuilder();
        
        //LOGICA DE PROCECSAMIENTO
        //for que recorra el arreglo de opciones y ejecute cada metodo segun la opcion(int) seleccionado
        for (int seleccion : opcion) {
            if (seleccion == peek) { // .peek para consultar sin retirar
                if (pila.isEmpty()) {
                    salida.append("Pila vacia, ");              
                } else  {
                    salida.append(pila.peek()).append(", ");
                }
            }
            if (seleccion == push) { // uso .push para insertar
                pila.push(valor[contador]);
                contador++;
            }

            // uso de .pop para remover y mostrar valor removido
            if (seleccion == pop) { 
                if (pila.isEmpty()) {
                    salida.append("Pila vacia, ");              
                } else  {
                    salida.append(pila.pop()).append(", ");
                }
            }
            if (seleccion == size) {
                //Mostrar el tamanio del registro (stack)
                salida.append(pila.size());
            }

            
        }
        System.out.println(salida.toString());
    }
}
