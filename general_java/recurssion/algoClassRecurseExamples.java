package general_java.recurssion;
import java.util.*;
public class algoClassRecurseExamples {
    /*public static void printValuesFrom0ToN(int number){
        if (number < 0) {
            return;
        }
        printValuesFrom0ToN(number - 1);
        System.out.println(number);

    }
    static void printValuesFromNTo0(int n) {
        if (n < 0){
            return;
        }
        System.out.println(n);
        printValuesFromNTo0(n - 1);
    }
    */


    static int fib(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int onePrev=fib(n - 1);
        int secPrev=fib(n - 2);

        System.out.println("One prev: "+onePrev);
        System.out.println("second Prev: "+secPrev);
        return onePrev+secPrev;
    }

    static int fibWithMemorization(int n,int array[])
    {
        if(n<=1)
        {
            return n;
        }
        if(array[n]!=-1)
        {
            return array[n];
        }
        int onePrev=fibWithMemorization(n-1,array);
        int twoPrev=fibWithMemorization(n-2,array);
        int finalResult=onePrev+twoPrev;
        array[n]=finalResult;
        return finalResult;
    }

    public static void recersivePrint(int count)
    {
        if(count==0)
        {
            return;
        }
        System.out.println("recursion "+"count: "+count); // 5 4 3 2 1
        recersivePrint(count-1);
        //System.out.println("count: "+count);
        System.out.println();
        recersivePrint(count-1);
    }

    static int stepWays(int n) {
        if (n<=1){
            return n;
        }
        int onePrev=stepWays(n - 1);
        int secPrev=stepWays(n - 2);

        /*System.out.println("One prev: "+onePrev);
        System.out.println("second Prev: "+secPrev);*/
        return onePrev+secPrev;
    }

    static int stepWaysMemorization(int n ,int[] array)
    {
        if(n<=1)
        {
            return n;
        }
        if(array[n]!=-1)
        {
            return array[n];
        }
        int waysFromOneBelow = stepWaysMemorization(n - 1, array);
        int waysFromTwoBelow = stepWaysMemorization(n - 2, array);
        int totalWays = waysFromOneBelow + waysFromTwoBelow;

        array[n]=totalWays;
        return totalWays;
    }

    static void main(String[] args) {
        /*int n=10;
        printValuesFrom0ToN(n);
        System.out.println();
        int number=5;
        printValuesFromNTo0(number);
        */
        int n=6;
        /*int res=fib(n);
        System.out.println("fib: "+res);*/

        /*int resStep=stepWays(n);
        System.out.println("ways: "+resStep);
*/
        int array[]=new int[n+1];
        Arrays.fill(array,-1);
        int stepWaysMEMO=stepWaysMemorization(n,array);
        System.out.println(stepWaysMEMO);

        int fibResult=fibWithMemorization(n,array);
        System.out.println(fibResult);

        /*int count=5;
        recersivePrint(count);*/
        int sample;


        

    }
}
