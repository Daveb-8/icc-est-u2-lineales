package stacks.exercises;


import java.util.Stack;

public class StacksEjercicios {

    
    public StacksEjercicios() {
        
        StackEjercicio1 entrada1 = new StackEjercicio1();
        entrada1.run(new int[]{2,2,1,3,4}, new Integer[]{5,6});
        StackEjercicio1 entrada2 = new StackEjercicio1();
        entrada2.run(new int[]{2,1}, new Integer[]{0,0});

        new StackEjercicio4().run();
        new StackEjercicio4().run();

    }

}
