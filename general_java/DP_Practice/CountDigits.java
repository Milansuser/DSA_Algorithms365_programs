package general_java.DP_Practice;

public class CountDigits {

    public static int getDigitCount(int [] array,int iterator)
    {
        // Base Condition
        if(iterator==array.length)
        {
            return 0;
        }

        return 1+getDigitCount(array,iterator+1);

    }

    static void main(String[] args) {
        int [] array={1,5,2,4,6,7};
        int iterator=0;
        int finalResult=getDigitCount(array,iterator);
        System.out.println(finalResult);
    }
}
