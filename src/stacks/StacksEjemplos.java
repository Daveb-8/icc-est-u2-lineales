package stacks;

import java.util.Stack;

import models.Person;

public class StacksEjemplos {

    public StacksEjemplos() {
        runEjemplo1();
        System.out.println("---------------------");
        runEjemplo2();
        System.out.println("---------------------");
        runEjemplo3();
        System.out.println("---------------------");
        runEjemplo4();
        System.out.println("---------------------");
    }

    private void runEjemplo4() {
        System.out.println("\nE4 -> Ejemplo Delimitadores");
        // (a+b) -> TRUE
        // (a+b) -> FALSE
        // [a+b) -> FALSE
        // {(a) + (a+b)} -> TRUE
        // [(a) (a+b}] -> FALSE
        // ([a] + {a+b}) -> TRUE
        // ([a + (a+b}) -> FALSE
        char [] expresion = {'{' , '('  , ')' ,  '('  , ')' , '}' };
        Stack<Character> pila = new Stack<>();

        /** 
         * utilizar un for para recorrer cada elemento de un arreglo, (de la expresion a comparar)
         * for (tipo de dato arreglo nombre variable : arreglo que se quiere recorrer 
         * instanciar un objeto clase Stack para almacenar solo losc aracteres de apertura y comparar con solo caracteres de salida
         * PRIMER OPCION -> crear una arreglo a recorrer con cada caracter de la expresion que sea apertura o cerradura
         * No se va a tener en cuenta caracteres fuera de ese rango ( si se lo hace, 
         * pueden exister errores en la validacion  de si el Stack esta vacio o no)
         * 
        **/
        for(char ch : expresion) {
            
            // condicional para buscar los simbolos de apertura dentro del arreglo de caracteres
            // si coinciden,  agregarlos a la pila previamente creada
            if (ch == '(' || ch == '[' || ch == '{' ) {
                pila.push(ch);
            }
            char ultimo = pila.peek();

            if ((ultimo == '(' && ch == ')'|| ultimo == '[' && ch == ']' || ultimo == '{' && ch == '}') ) {
                pila.pop();
            }
        }   
        if (pila.isEmpty()) {
            System.out.println("Es correcto");
        } else {
            System.out.println("Es incorrecto");
        }                     
        
        /**
         *  SEGUNDA OPCION Y MAS EFICIENTE -> el dividr la expresion en caracteres se lo tiene que hacer manualmente. Sin emabrgo, 
         * si se lo repreenta como String entonces dicho problema se resuelve.
         * Pero en String, la expresion en si no es un arreglo. Entonces se utiliza el emtodo .toCharArray() para crear esa linea de texto 
         * automaticamente en un arreglo de caracteres.
         * Esto es mas util sobretodo cuando queremos incluir toda la expresion mas facilmente y 
         * no solamente evaluar las aperturas o cierres pero todos los elementos de la expreison
         * 
         * 
         * String expresion = "{(a)+(a+b)}";
         * Stack<Character> pila = new Stack<>();
         * for(char ch : expresion.toCharArray()) {
         *      if (ch == '(' || ch == '[' || ch == '{' ) {
                     pila.push(ch);
            }
            char ultimo = pila.peek();

            if ((ultimo == '(' && ch == ')'|| ultimo == '[' && ch == ']' || ultimo == '{' && ch == '}') ) {
                pila.pop();
            }
        }   
        if (pila.isEmpty()) {
            System.out.println("Es correcto");
        } else {
            System.out.println("Es incorrecto");
        }                              
         */
        
    }

    private void runEjemplo3() {
        System.out.println("\nE3 -> Stack de Objetos");
        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1, "Juan" , 20));
        stack.push(new Person(2, "Maria" , 22));
        stack.push(new Person(3 , "Ana" , 24));
        stack.push(new Person(4, "Pedro" , 25));
        stack.push(new Person(5, "Juan" , 30));

        System.out.println("Pila\t" + stack);
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\t" + stack.size());

    }

    private void runEjemplo2() {
        System.out.println("\nE2 -> Stack");
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t"+  stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tamanio\t" + stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);

    }

    private void runEjemplo1() {
        System.out.println("E1 - Stack con arreglo");
        int [] stack = new int [5];
        int size = 0;

        // suma uno a la posicion desde size = 0
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        // Peek
        System.out.println("Top: " + stack[size-1]);

        // Pop
        // uso de -- o ++ suma o resta uno pero luego de la operacion previa (no es similar a a-1)
        int value = stack[--size];

        System.out.println("Saque ->" + value);
        System.out.println("New Top ->" + stack[size-1]);
        System.out.println("Tamanio ->" + size);
        System.out.println("Tamanio ->" + stack.length);




      
    }

    
}
