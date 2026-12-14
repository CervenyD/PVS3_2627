package zloOfMyOwn.oop.adtsBolest.Genericss;


public class GenericcLinkk<T/*, A, U, O, N*/>  // extends can also extend stuff like class 'Number', not just Interfaces
{
    T data;  // Now can take anything
    GenericcLinkk<T> next;

    void printLinkk()
    {
       // T type = data;
        GenericcLinkk<T> currentt = this;
        while(currentt.next != null)
        {
            System.out.printf("[DATA : %s] -> ", currentt.data.toString()); // C MENTIONED?
        }
    }

    public static void main(String[] args)
    {
        Que<Integer> integerQue = new Que<>();

        integerQue.enqueue(1);
        integerQue.enqueue(9);
        integerQue.enqueue(8);
        integerQue.enqueue(7);

        System.out.println(integerQue.dequeue());

        Que<String> stringQue = new Que<>();
        stringQue.enqueue("Welcome");
        stringQue.enqueue("Parkimlier");
        stringQue.enqueue("Mark Applier");
        stringQue.enqueue("John E");
        stringQue.enqueue("Market Pliers");
        stringQue.enqueue("El Fishbach");


    }
}

 //E

 class Que<E>
{
    GenericcLinkk<E> first, last;

    void enqueue(E toAdd)
    {
        //
        GenericcLinkk<E> link = new GenericcLinkk<E>();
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
    E dequeue()
    {
        if (first == null) return null;
        E toReturnn = first.data;
        first = first.next;


        return toReturnn;
    }
    int getSize()
    {
        int sizeCounter = 1;
        GenericcLinkk<E> helper = first;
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