package zloOfMyOwnRequiem;

public interface StackThing<T>
{
    void push(T thing); //--Generics later--  GENERICS NOW
    T pop();
    T peek();
    boolean isEmpty();    
} 