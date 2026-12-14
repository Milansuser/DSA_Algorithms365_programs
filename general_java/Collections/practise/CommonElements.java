package general_java.Collections.practise;

import java.util.ArrayList;
import java.util.HashSet;

public class CommonElements
{
    public static HashSet<Integer> getCommonElements(ArrayList<Integer> list1,ArrayList<Integer> list2)
    {
        HashSet<Integer> result1 = new HashSet<>(list1);
        HashSet<Integer> compare=new HashSet<>();



















        for(int element:list2)
        {
            if(result1.contains(element))
            {
                compare.add(element);
            }
        }

        return compare;

    }

    static void main(String[] args) {
        ArrayList<Integer> list1=new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(2);
        list1.add(3);
        // 1 2 2 3
        ArrayList<Integer> list2=new ArrayList<>();
        list2.add(2);
        list2.add(2);
        list2.add(3);
        list2.add(4);
        // 2 2 3 4
        HashSet<Integer> result=getCommonElements(list1,list2);
        System.out.println(result);
    }
}
