package general_java.DP_Practice;

public class ReverseElements {

    public static void printReverseInArray(int [] array,int iterator)
    {
        if(iterator==array.length)
        {
            return;
        }

        //System.out.println(array[iterator]+" "); // --> prints the exact order

        printReverseInArray(array,iterator+1);

        System.out.println(array[iterator]+" "); // --> prints the reverse order
    }
    static void main(String[] args) {
        int []array={1,2,3,4,5};
        int iterator=0;
        printReverseInArray(array,iterator);
    }
}
