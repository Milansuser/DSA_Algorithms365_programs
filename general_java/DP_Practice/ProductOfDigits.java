package general_java.DP_Practice;

public class ProductOfDigits {
    public static int getProductOfDigits(int [] array,int iterator)
    {
        if(iterator==array.length)
        {
            return 1;
        }
        System.out.println("Going down: " + array[iterator]);

        int result = array[iterator] * getProductOfDigits(array, iterator + 1);

        System.out.println("Coming back: " + array[iterator] + " -> " + result);
        return result;

    }

    static void main(String[] args) {
        int [] array={2,3,4};
        int iterator=0;
        int result=getProductOfDigits(array,iterator);
        System.out.println(result);
    }
}
