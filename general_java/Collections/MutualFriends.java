package general_java.Collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class MutualFriends
{
    static ArrayList<String> getMutualFriends(ArrayList<String> FriendsList1, ArrayList<String> FriendsList2)
    {
        ArrayList<String> mutualFriends=new ArrayList<String>();

        for(int i=0;i<FriendsList1.size();i++)
        {
            String name=FriendsList1.get(i);
            for(int j=0;j<FriendsList2.size();j++)
            {
                String name2=FriendsList2.get(j);
                if(name.equalsIgnoreCase(name2))
                {
                    mutualFriends.add(name);
                }
            }
        }

        System.out.println(FriendsList1.size());
        System.out.println(FriendsList2.size());
        return mutualFriends;

    }

    static ArrayList<String> getMutualFriendsV2(ArrayList<String> FriendsList1, ArrayList<String> FriendsList2)
    {
        ArrayList<String> mutualFriends = new ArrayList<String>();
        for (String friend : FriendsList1) {
            for (String friend2 : FriendsList2) {
                if (friend.equalsIgnoreCase(friend2)) {
                    mutualFriends.add(friend);
                }
            }

        }
        return mutualFriends;
    }

    static ArrayList<String> getMutualFriendsFast(ArrayList<String> FriendsList1, ArrayList<String> FriendsList2) {
        ArrayList<String> mutualFriends = new ArrayList<String>();

        // Hash Set

        HashSet<String> listOneSet=new HashSet<String>();

        for (String name : FriendsList1)
        {
            listOneSet.add(name.toLowerCase());
        }
        for(String name2:FriendsList2)
        {
            if(listOneSet.contains(name2.toLowerCase()))
            {
                mutualFriends.add(name2);
            }
        }
        return mutualFriends;
    }

    static ArrayList<String> getMutualFriendsSuperFast(ArrayList<String> FriendsList1, ArrayList<String> FriendsList2) {
        ArrayList<String> mutualFriends = new ArrayList<String>();

        // Hash Map
        HashMap<String,Integer> listOneMap=new HashMap<String,Integer>();

        for (String name : FriendsList1)
        {
            listOneMap.put(name.toLowerCase(),1);
        }
        for(String name2:FriendsList2)
        {
            if(listOneMap.containsKey(name2.toLowerCase()))
            {
                mutualFriends.add(name2);
            }
        }
        return mutualFriends;
    }



    static void main(String[] args) {
        ArrayList<String> list1=new ArrayList<String>();
        ArrayList<String> list2= new ArrayList<String>();

        list1.add("milan");
        list1.add("yashu");
        list1.add("lalitha");
        list1.add("shankar");
        System.out.println(list1);

        list2.add("shankar");
        list2.add("lalitha");
        list2.add("shreyas");
        list2.add("praji");
        list2.add("pavi");
        System.out.println(list2);

        ArrayList<String> mutualFriends=getMutualFriends(list1,list2);
        System.out.println(mutualFriends);

        System.out.println();
        ArrayList<String> getMutualFriendsV2=getMutualFriendsV2(list1,list2);
        System.out.println(getMutualFriendsV2);

        System.out.println();
        ArrayList<String> getMutualFriendsFast=getMutualFriendsFast(list1,list2);
        System.out.println(getMutualFriendsFast);

        System.out.println();
        ArrayList<String> getMutualFriendsSuperFast=getMutualFriendsSuperFast(list1,list2);
        System.out.println(getMutualFriendsSuperFast);



    }
}
