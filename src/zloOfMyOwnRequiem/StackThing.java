package zloOfMyOwnRequiem;

public interface StackThing
{
    void push(String thing); //Generics later
    String pop();
    String peek();
    boolean isEmpty();    
} 