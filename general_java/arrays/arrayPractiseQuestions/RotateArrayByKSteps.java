package general_java.arrays.arrayPractiseQuestions;

// Example: Input: nums = [1,2,3,4,5,6,7], k = 3
// Output: [5,6,7,1,2,3,4]

public class RotateArrayByKSteps
{
    public static void rotateArrayByKSteps(int []array,int key)
    {
        int place=0;
        //empty new array
        int[] var =new int[array.length];

        for(int element=array.length-key;element<array.length;element++)
        {
            var[place]=array[element];
            place++;
        }

        // to copy all the remaining elements to new array only
        for(int remaining=0;remaining<array.length-key;remaining++)
        {
            var[place]=array[remaining];
            place++;
        }

        //print the array
        for(int i=0;i<array.length;i++)
        {
            System.out.print(var[i]+" ");
        }

    }
    public static void main(String[] args) {
        int []array={1,2,3,4,5,6,7};
        int k=3;
        rotateArrayByKSteps(array,k);
    }
}