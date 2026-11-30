package general_java.recurssion;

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

        int resStep=stepWays(n);
        System.out.println("ways: "+resStep);

        /*int count=5;
        recersivePrint(count);*/


    }
}
