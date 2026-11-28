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


        printAll(thingsList);



    }
}
    class Thing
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

        @Override
        public String toString() {
            
            return name + ", Quality : " + quality + ", How much : " + quantity;
        }
    }