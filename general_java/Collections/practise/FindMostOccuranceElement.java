package general_java.Collections.practise;

import java.util.ArrayList;
import java.util.HashSet;

public class FindMostOccuranceElement
{
    // Using the ArrayList the complexity is : O(n²)
    public static ArrayList<Integer> OccurenceElement(int [] array)
    {
        ArrayList<Integer> list=new ArrayList<>();
        ArrayList<Integer> resultList= new ArrayList<>();
        for (int j : array) {
            if (list.contains(j)) {
                resultList.add(j);
            } else {
                list.add(j);
            }
        }
        return resultList;

    }

    public static HashSet<Integer> getOccurenceElement(int[] array)
    {
        if(array==null || array.length==0)
        {
            System.out.println("Array is empty");
            return new HashSet<>();
        }

        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer> resultset=new HashSet<>();
        for(int i=0;i<array.length;i++)
        {
            if(set.contains(array[i]))
            {
                resultset.add(array[i]);
            }
            else{
                set.add(array[i]);
            }
        }
        return resultset;

    }


    static void main(String[] args) {
        int[] array={2,2,3,1,1,5,6,7,7};

        ArrayList<Integer> iterator=OccurenceElement(array);
        for(int values:iterator)
        {
            System.out.println(values);
        }

        HashSet<Integer> hash=getOccurenceElement(array);
        for(int values:hash)
        {
            System.out.println(values);
        }


    }
}
