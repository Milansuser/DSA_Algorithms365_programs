package general_java.Collections.practise;

import java.util.ArrayList;
import java.util.HashSet;

public class FirstRepeatingElement
{
    public static int getFirstRepeatingElement(ArrayList<Integer> list)
    {
        int result=0;

        HashSet<Integer> set=new HashSet<>();

        for(int value:list)
        {
            if(set.contains(value))
            {
                return value;
            }
            set.add(value);
        }
        return result;


    }

    static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(7);
        list.add(3);
        list.add(9);
        list.add(3);
        list.add(7);

        int result=getFirstRepeatingElement(list);
        System.out.println("The first repeating element in an array list is : "+result);


    }
}
