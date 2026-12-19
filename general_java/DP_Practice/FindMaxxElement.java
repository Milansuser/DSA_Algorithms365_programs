package general_java.DP_Practice;

public class FindMaxxElement {

    public static int  getMaxElement(int [] array,int iterator)
    {
        if(iterator==array.length)
        {
            return 1;
        }
        // Max of the rest of the array
        int maxOfRest = getMaxElement(array, iterator + 1);

        // Compare current element with the max of the rest
        return Math.max(array[iterator], maxOfRest);

    }
    static void main(String[] args) {
        int []array={2,7,3,6,1,3,9,7};
        int iterator=0;
        int maxElement=getMaxElement(array,iterator);
        System.out.println(maxElement);

    }
}
