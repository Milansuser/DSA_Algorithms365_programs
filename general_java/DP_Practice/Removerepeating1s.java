package general_java.DP_Practice;

public class Removerepeating1s {
    public static void recurse(int n)
    {
        if(n==5)
        {
            System.out.println("The number is equal to 5 so returned");
            return;
        }
        System.out.println(n);

        recurse(n+1);

    }

    static void main(String[] args) {
        int n=0;
        recurse(n);
    }
}
