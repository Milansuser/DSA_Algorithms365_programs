package general_java.Collections;
import java.util.*;
public class StackUseArrayListMain
{
    static void main(String[] args) {
        StackUsingArrayList stack=new StackUsingArrayList(4);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        int res=stack.pop();
        System.out.println(res);

    }
}
