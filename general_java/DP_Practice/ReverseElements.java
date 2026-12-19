package general_java.DP_Practice;

public class ReverseElements {

    public static void printReverseInArray(int [] array,int iterator)
    {
        if(iterator==array.length)
        {
            return;
        }

        printReverseInArray(array,iterator+1);
        System.out.println(array[iterator]+" ");
    }
    static void main(String[] args) {
        int []array={1,2,3,4,5};
        int iterator=0;
        printReverseInArray(array,iterator);
    }
}
