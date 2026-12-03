package general_java.LinkedListByStack;

public class mainStackLL {

    public static void main(String[] args) {
        StackLL stack=new StackLL();
        System.out.println("------------------------------");
        System.out.println("Initially");
        System.out.println("------------------------------");

        stack.display();

        System.out.println();
        System.out.println("Is Empty: "+stack.isEmpty());

        System.out.println("------------------------------");
        System.out.println("push element");
        System.out.println("------------------------------");
        System.out.println();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println();
        stack.display();

        System.out.println("------------------------------");
        System.out.println("peek top element");
        System.out.println("------------------------------");

        System.out.println("stack peek element: "+stack.peek());

        System.out.println("------------------------------");
        System.out.println("peek by position");
        System.out.println("------------------------------");

        System.out.println("position 1: "+stack.peek(1));
        System.out.println("position 2: "+stack.peek(2));
        System.out.println("position 3: "+stack.peek(3));
        System.out.println("position 4: "+stack.peek(4));
        System.out.println("position 5: "+stack.peek(5));
        System.out.println("position 5: "+stack.peek(6));

        System.out.println("------------------------------");
        System.out.println("pop operations");
        System.out.println("------------------------------");

        int data=stack.pop();
        System.out.println(data);

        System.out.println();

        System.out.println("------------------------------");
        System.out.println("display");
        System.out.println("------------------------------");

        stack.display();

        System.out.println("------------------------------");
        System.out.println("top after pop");
        System.out.println("------------------------------");

        System.out.println("top element: "+stack.peek());

        System.out.println("------------------------------");
        System.out.println("pop remaining elements");
        System.out.println("------------------------------");

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        System.out.println();
        stack.display();

        System.out.println();
        System.out.println("stack isEmpty: "+stack.isEmpty());

        System.out.println();
        System.out.println("stack peek: "+stack.peek());

        System.out.println();
        System.out.println("stack pop: "+stack.pop());






    }
}
