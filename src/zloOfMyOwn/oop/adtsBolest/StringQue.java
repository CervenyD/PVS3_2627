package zloOfMyOwn.oop.adtsBolest;


public class StringQue
{
    QueLink first, last;

    void enqueue(String toAdd)
    {
         //
        QueLink link = new QueLink();
        link.data = toAdd;
        //empty
        if (first == null)
        {
            first = link;
            // last = link;
        }
        else
        {
            //some1 in que
            last.next = link;
           // last = link;

        }
        last = link;
    }
    String dequeue()
    {
        if (first == null) return null;
        String toReturnn = first.data;
        first = first.next;


       return toReturnn;
    }
    int getSize()
    {
        int sizeCounter = 1;
        QueLink helper = first;
        if (helper == null){
            return 0;
        }

        //dokud vedle tebe neco je...
        while (helper.next != null){
            sizeCounter++;
            helper = helper.next;
        }
        return sizeCounter;
    } // TODO : taken from minen't code, learn how ts works etc etc idgaf rn gotta focus
}
class QueLink
{
    String data;
    QueLink next;
}