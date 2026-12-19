package general_java.DP_Practice;

public class consecativeZero {
    public static void printBinaryConsecativeOne(int n, int lastnumber, String Str){

        if(n == 0){

            System.out.println(Str);
            return;
        }


        printBinaryConsecativeOne((n-1), 0, Str + "0");


        if(lastnumber == 0){

            printBinaryConsecativeOne((n-1),1 , Str + "1");
        }

    }

    public static void main(String [] args){

        int n = 3;
        int lastnumber = 0;

        printBinaryConsecativeOne((n) , lastnumber , " ");


    }

}
