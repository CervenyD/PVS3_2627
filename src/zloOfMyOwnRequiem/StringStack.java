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
            //
        }
        data[onTop] = thing; //adds data to top
        onTop++; //the next item's gonna be the new top 
    }

    @Override
    public String pop()
    {
       
        return null;
    }

    @Override
    public String peek()
    {
        
        return null;
    }

    @Override
    public boolean isEmpty()
    {
        
        return false;
    }
    
    
    

}
