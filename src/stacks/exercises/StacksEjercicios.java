package stacks.exercises;


import java.util.Stack;

public class StacksEjercicios {

    
    public StacksEjercicios() {

        /** 
          *  Uso de parametros en el metodo run para poder 
          *  ejecutar multiples escenarios en un solo metodo
        **/

        // Uso de varios objetos debido a que la instanciacion de un objeto clase
        // Stack es global y guarda cada modificacion realizada por cada .run() y se mezclan
        StackEjercicio1 entrada1 = new StackEjercicio1(); 
        entrada1.run(new int[]{2,2,1,3,4}, new Integer[]{5,6});
        StackEjercicio1 entrada2 = new StackEjercicio1();
        entrada2.run(new int[]{3,1}, new Integer[]{0,0});

        // Se instancia el objeto pila entro del metodo run()
        // Por consecuencia cada llamada al metodo genera su propia pila, no se mezclan
        StackEjercicio3 escenarios = new StackEjercicio3();
        escenarios.run(new int[]{1,2,3,}, 2);
        escenarios.run(new int[]{1}, 5);
        escenarios.run(new int[]{1}, 0);

        // uso de metodos auxiliares para crear escenarios y llamarlos
        // dentro del metodo public void run() 
        new StackEjercicio4().run();
        new StackEjercicio4().run();

        new StackEjercicio6().run();
        new StackEjercicio9().run();
        new StackEjercicio10().run();
        new StackEjercicio12().run();

        

    }

}
