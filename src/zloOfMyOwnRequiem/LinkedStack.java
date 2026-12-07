package zloOfMyOwnRequiem;

public class LinkedStack implements StackThing
{
    Link data;
    @Override
    public void push(String thing)
    {
        Link currentChosen = data; //a wholeass string o' data
        
        while (currentChosen.getCurrent() != null)
        {
            currentChosen = currentChosen.getNext();
        }
    }
    @Override
    public String pop()
    {
        
        return "";
    }
    @Override
    public String peek()
    {
        
        return "";
    }
    @Override
    public boolean isEmpty()
    {
        
        return false;
    }






    
}
class Link
{
    private String current;
    private Link next;
    public Link getNext()
    {
        return next;
    }
    public String getCurrent()
    {
        return current;
    }
}