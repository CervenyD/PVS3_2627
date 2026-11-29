package zloOfMyOwnRequiem;

import java.util.*;


public class TryinOutComparin
{
    
    static void printAll(ArrayList<Thing> thingz)
    {
        System.out.println("-----------------------------------------");
        for (Thing t: thingz)
        {
            System.out.println(t);
        }
        System.out.println("-----------------------------------------");
    }
    public static void main(String[] args)
    {
        ArrayList<Thing> thingsList = new ArrayList<Thing>();
        
        thingsList.add(new Thing("CD", "Good", 7));
        thingsList.add(new Thing("Booklet", "Torn", 2));
        thingsList.add(new Thing("Yuri Manga", "Pristine", 2_000_000));
        thingsList.add(new Thing("PCB", "Used", 1));
        thingsList.add(new Thing("Assorted minerals", "Good", 1));


        Collections.shuffle(thingsList);
        Collections.sort(thingsList);
        
        //Collections.sort(thingsList.reversed()); // pro obracenej output ofc

        //Anon class 
        /*Comparator<Thing> byQualityANON = new Comparator<Thing>()
        {
            @Override
            public int compare(Thing th1, Thing th2)
            {
                return th1.quality.toLowerCase().compareTo(th2. quality.toLowerCase());
            }
        };*/
        //thingsList.sort(byQualityANON);
        


        printAll(thingsList);



    }
}
class Thing implements Comparable<Thing>
{
    String name;
    String quality;
    int quantity;
    public Thing(String name, String quality, int quantity)
    {
        this.name = name;
        this.quality = quality;
        this.quantity = quantity;
    }

    /*@Override // natural by quantity (vzestupne)
    public int compareTo(Thing th)
    {
        
        return this.quantity - th.quantity;
    }*/

    //Nemuzu delat vic compareTo bo proste override yk
    
    @Override 
    public int compareTo(Thing th) // by jmeno abecedne
    {
        
        return this.name.toLowerCase().compareTo(th.name.toLowerCase());
    }
    
    // AAAND HERE COME COMPARATORY
    public Comparator<Thing> BY_QTY = new Comparator<Thing>()
    {
        @Override
        public int compare(Thing th1, Thing th2)
        {
            return Integer.compare(th1.quantity, th2.quantity);
        }
    };




    @Override
    public String toString() {
        
        return name + ", Quality : " + quality + ", How much : " + quantity;
    }
}