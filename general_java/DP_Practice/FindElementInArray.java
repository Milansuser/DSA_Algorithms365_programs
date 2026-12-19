package general_java.DP_Practice;

/*
 Question: Get the index values for the key element in an array
 Approach : DP

 array[]={0,1,4,2,5,2,2,7}
 key = 2
 result = 3 5 6
*/
public class FindElementInArray {
    public static void getIndexOfKeyElement(int [] array,int key,int iterator)
    {

        if(iterator== array.length)
        {

            return;
        }

        if(key==array[iterator])
        {
            System.out.println(iterator);
        }


        getIndexOfKeyElement(array,key,iterator+1);

    }

    static void main(String[] args) {
        int []array={0,1,4,2,5,2,2,7};
        int key=2;
        int iterator=0;
        getIndexOfKeyElement(array,key,iterator);
    }
}
