package general_java.Generics;

public class PairMain
{
    static void main(String[] args) {
        Pair<String, Integer> pair = new Pair<String, Integer>("milan",69);
        System.out.println("Key is: "+pair.getKey());
        System.out.println("Value is: "+pair.getValue());



    }
}
