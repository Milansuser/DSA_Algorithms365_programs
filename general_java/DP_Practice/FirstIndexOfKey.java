package general_java.DP_Practice;

public class FirstIndexOfKey
{
    public static int getFirstIndexOfKey(int [] array,int iterator,int target)
    {
        if(iterator==array.length)
        {
            System.out.println("Element not found");
            return -1;
        }

        if(target==array[iterator])
        {
            System.out.println("found at Index: "+iterator);
            return iterator;
        }

        return getFirstIndexOfKey(array,iterator+1,target);


    }
    static void main(String[] args) {
        int []array ={5,8,3,8};
        int iterator=0;
        int target=0;
        int result=getFirstIndexOfKey(array,iterator,target);
        System.out.println(result);

    }
}
