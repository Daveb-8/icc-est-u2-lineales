package stacks.exercises;

import java.util.Stack;

public class StackEjercicio1 {

    public void run(int opcion, Integer valor) {
        System.out.println("-------------------------------------");
        System.out.println("Registro de numeros");
        Stack<Integer> pila = new Stack<>();
        if (opcion == 1) { // .peek para consultar sin retirar
            if (pila.isEmpty()) {
                System.out.println("Pila vacia");              
            } else  {
                System.out.println(pila.peek());
            }
        }
        if (opcion==2) { // uso .push para insertar
            pila.push(valor);
        }

        // uso de .pop para remover y mostrar valor removido
        if (opcion ==3) { 
            if (pila.isEmpty()) {
                System.out.println("Pila vacia");              
            } else  {
                System.out.println(pila.pop());
            }
        }

        //Mostrar el tamanio del registro (stack)
        System.out.println(pila.size());


            
      

      
    }

    


}
