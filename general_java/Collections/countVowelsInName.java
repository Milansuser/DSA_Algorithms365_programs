package general_java.Collections;
import java.util.ArrayList;
public class countVowelsInName
{
    void main()
    {
        ArrayList<String> nameList=new ArrayList<String>();
        nameList.add("milan");
        nameList.add("shreyas");
        nameList.add("hitash");
        nameList.add("yash");


        nameList.removeFirst();

        for(int i=0;i<nameList.size();i++)
        {
            String name=nameList.get(i);
            System.out.println(name+" "+" length = "+name.length());

        }

        if(nameList.contains("hitash")){
            System.out.println("he is present");
        }


    }
}
