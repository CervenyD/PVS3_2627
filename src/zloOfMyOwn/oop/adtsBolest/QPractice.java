package zloOfMyOwn.oop.adtsBolest;

import java.util.LinkedList;
import java.util.Queue;

public class QPractice
{
    static void dramaPause(int n)
    {

        try
        {
            Thread.sleep(n);
        }
        catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args)
    {
/*        StringQue laRuletta = new StringQue();

        laRuletta.enqueue("Typek1");
        laRuletta.enqueue("Typek2");
        laRuletta.enqueue("Typek3");
        laRuletta.enqueue("Typek4");
        laRuletta.enqueue("Typek5");
        laRuletta.enqueue("Typek6");

        String onTurn;

        while (laRuletta.getSize() > 1)
        {
            onTurn = laRuletta.dequeue();
            System.out.println();

            dramaPause(500);
            if(Math.random() > 0.16)
            {
                System.out.println(onTurn + "'s heart wavers as the hammer clicks, yet nothing else.");
                laRuletta.enqueue(onTurn);
            }
            else
            {
                System.out.println(onTurn + " got disintegrated.");
            }
        }

*/

        LinkedList<Playa> playas = new LinkedList<>();
        playas.add(new Playa("Neumim"));
        playas.add(new Playa("Delat"));
        playas.add(new Playa("Jmena"));
        playas.add(new Playa("Idk"));
        playas.add(new Playa("Idk2"));
        playas.add(new Playa("Idk3"));

        //LinkedList uses all of em methods
        Queue<Playa> playaQ = playas;

        Playa current;


        //while(!playaQ.isEmpty()) bro where are we, Auschwitz-Birkenau?
        while (playaQ.size() > 1)
        {
            current = playaQ.poll();
            System.out.println("This guy playin rn : " + current.name);
            dramaPause(500);

            if(Math.random() > 16)
            {
                System.out.println(current.name + " Alive rn");
            }
            else
            {
                System.out.println(current.name + " rest in pepperoni");
            }


        }
        System.out.println(playaQ.poll() + " won ggwp");






    }
}
class Playa
{
    String name;
    int score;

    public Playa(String name) {
        this.name = name;
        this.score = 0;
    }

    void scorePluss(int addAmnt)
    {
        score += addAmnt;
    }



}
