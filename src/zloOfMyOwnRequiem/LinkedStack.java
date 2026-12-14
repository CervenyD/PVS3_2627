package zloOfMyOwnRequiem;

public class LinkedStackk implements StackThing
{
    Linkk data;
    @Override
    public void push(String thing)
    {
        Linkk currentChosen = data; //a wholeass string o' data
        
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
class Linkk
{
    private String current;
    private Linkk next;
    public Linkk getNext()
    {
        return next;
    }
    public String getCurrent()
    {
        return current;
    }
}
//This whole thing's basically a template i think (even tho i didnt complete this yet)