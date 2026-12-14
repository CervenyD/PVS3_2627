package zloOfMyOwn.oop.adtsBolest.Genericss;

public class SomeSortaThingIdrk
{
    static <AllAroundTheWorld> void printArr(AllAroundTheWorld[] arrayy)
    {            //Genericc <(literaly anything here)>if defined, usable everywhere sorta
        // Miku da yo
        for (AllAroundTheWorld thing : arrayy) {
            System.out.println(thing.toString());
        }
    }
    static <E> E lastElement(E[] arr)
    {
        E lastElem = arr[arr.length-1];
        return lastElem;

    }
    static <M extends Comparable<M>> M maxElement(M[] arrayyy)
    {
        //int maximummm = Integer.MIN_VALUE;
        M maximummm = arrayyy[0];

        for (M thing : arrayyy)
        {
            if (maximummm.compareTo(thing) < 0)  //Maximum smaller than thing
            {
                maximummm = thing;
            }
        }
        return maximummm;
    }



    public static void main(String[] args)
    {
    int[] nummz;  // Wouldnt work with Generics, all primitive DTs wont work. Gotta use wrapper classes.

    Integer[] wrapperNummz = {1,2,3,4,5};
    String[] yarn = {"Wassup", "Beijing","H"};


    printArr(wrapperNummz);
    printArr(yarn);


    System.out.println(maxElement(wrapperNummz));



    }
}
