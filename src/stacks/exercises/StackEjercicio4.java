package stacks.exercises;

import java.util.Arrays;

public class StackEjercicio4 {

    // crear atributos que usan cada uno de los metodos peek, pop...
    private int[] pilaFija; // creacion arreglo
    private int contador; // contador/indice/posicion para registrar cada elemtento

    // Uso de contructor vacio para instanciar en la clase StacksEjercicios.java
    public StackEjercicio4() {
        this.contador = 0;
    }

    //Uso de constructor para crear el arreglo con la capacidad indicada
    // y validar capacidad mayor que cero
    public StackEjercicio4(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser mayor que cero");
        }
        this.pilaFija = new int[capacidad];
        this.contador = 0;
    }

    public void run() {
        
        System.out.println("-------------------------------------");
        System.out.println("Pila de capacidad fija");

        escenario1();
        System.out.println("-------------------------------------");
        escenario2();
    }

    // INSTRUCCIONES PARA CADA ESCENARIO        
    // Creacion de los metodos para cada escenario 
    public void escenario2() {
        StackEjercicio4 pilaFija2 = new StackEjercicio4(2);
        System.out.println("Capacidad 2; push 4, push 5 ,push 6");

        pilaFija2.push(4);
        pilaFija2.push(5);
        try {
            pilaFija2.push(6);
        } catch (IllegalStateException e) {

            // variable e que guarda el mensaje del primer Illegal
            //StateException que se lanza en el metodo push().
            System.out.println(e.getMessage());
        }

        pilaFija2.imprimirPila();

    }
    public void escenario1() {
       System.out.println("Capacidad 1; push 8, pop ,push 9");
       StackEjercicio4 pilaFija1 = new StackEjercicio4(1);
       pilaFija1.push(8);
       pilaFija1.pop();
       pilaFija1.push(9);
       pilaFija1.imprimirPila();

    }

    // LOGICA DE PROCESAMIENTO 
    // Metodos que son llamados para cada escenario
    public void push(int valor) {
        if (contador < pilaFija.length) {
            pilaFija[contador] = valor;
            contador++;
        } else {
            throw new IllegalStateException("Pila llena para push: " + valor);
        }
    }

    // retornar el valor int ya que el emtodo de stacks elimina y retorna
    // es posible guardar el valor en una variable para usarlo despues
    public int pop() {

        // uso de metodo creado en vez de contador > 0
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacia");
        } else {

            //restas uno para ubicar el indice del ultimo elemnto y no el tamanio
            contador--;
            int valorBorrado = pilaFija[contador];
            
            // actua como eliiminar aunque en teoria no puedes
            // eliminar un elemento de un arreglo, solo se puede sobreescribir
            pilaFija[contador] = 0; 
            return valorBorrado;
        } 
    }
    // metodo para consultar y RETORNAR ultimo elemento
    public int peek() {

        // uso de metodo creado en vez de contador > 0
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacia");
        } else {

            int valorPeek = pilaFija[contador - 1];
            return valorPeek;
        }
    }

    public int size() {
        return contador;
    }
    public boolean isEmpty() {
        
        // si el contador/capacidad es 0
        // el arreglo esta vacio, no hay elementos
        return contador == 0;
    }

    public void imprimirPila() {
    System.out.println(Arrays.toString(Arrays.copyOf(pilaFija, contador)));
    }
}


