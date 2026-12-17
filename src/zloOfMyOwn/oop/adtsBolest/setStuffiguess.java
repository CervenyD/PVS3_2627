package zloOfMyOwn.oop.adtsBolest;

import java.util.*;

public class setStuffiguess
{
    public static void main(String[] args)
    {

      /*  ArrayList<Integer> numz= new ArrayList<>();
        for (int i = 0; i < 100; i++)
        {
            while () //while it contains, run until unique, then rinse and repeat
        }
        Collections.sort(numz);
        numz.clear();



        int randNum = (int)(Math.random()*150+1);
        if (numz.contains(randNum))
        {
            numz.add(rand)
        }
*/
        Set<Integer> uniqNummz = new HashSet<>();

        while(uniqNummz.size() < 100)
        {
            uniqNummz.add((int)(Math.random() * 151));
        }

        List<Integer> uniqNummzList = new ArrayList<>(uniqNummz);



    }
}
