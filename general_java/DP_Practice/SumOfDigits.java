package general_java.DP_Practice;

public class SumOfDigits {

    public static int getSumOfDigits(int []array,int iterator)
    {
        if(iterator==array.length)
        {
            return 0;
        }

        return array[iterator]+getSumOfDigits(array,iterator+1);

    }
    static void main(String[] args) {
        int [] array={1,2,3,4,7};
        int iterator=0;
        int finalResult=getSumOfDigits(array,iterator);
        System.out.println(finalResult);
    }
}
