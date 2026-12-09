package general_java.Generics;

public class DemoGen
{
    static void main(String[] args) {
        Box<Integer> Box=new Box<Integer>(10);
        int value=Box.get();
        System.out.println(value);

        /*Box<String> BoxString=new Box<>("milan");
        String name=Box.get();
        System.out.println(name);*/

        Box<String> StringBox=new Box<String>("milan");

        System.out.println(StringBox.get());

    }
}
