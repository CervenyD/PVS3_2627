package zloOfMyOwnRequiem;

public class StringStack implements StackThing
{
    
    public String[] data;
    int onTop;

    private static final int DEFAULT_SIZE = 16;

    StringStack() //constructor not public cuz main func in class
    {
        data = new String[DEFAULT_SIZE];
        onTop = 0;
    }

    @Override
    public void push(String thing)
    {
        if (onTop == data.length)
        {
            arrayExpansion();
        }
        data[onTop] = thing; //adds data to top
        onTop++; //the next item's gonna be the new top 
    }
    private void arrayExpansion()
    {
        String[] anothaArr = new String[(int) (data.length *2)]; //Enlages the arr to 2 times its current size
        for (int i = 0; i < data.length; i++)
        {
            anothaArr[i] = data[i];
        }
        data = anothaArr; //anothaArr becomes the new data, and thus data ceases to exist
    }
    @Override
    public String pop()
    {
        if (isEmpty())
        {
        return null;
        }
        else
        {
            onTop--; // bcus it points on empty space to be filled
            return data[onTop];
        }
    }

    @Override
    public String peek()
    {
        if (isEmpty())
        {
        return null;
        }
        return data[onTop-1];
    }

    @Override
    public boolean isEmpty()
    {
        return onTop == 0; // i guess thiss returns like a logic thing since it's comparing shit
    }
    
    
    

}
