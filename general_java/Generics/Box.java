package general_java.Generics;

public class Box<T>
{
    private T value;


    public Box(T value){
        this.value=value;
    }

    public T get()
    {
        return value;
    }


    public void set(T newValue)
    {
        this.value=newValue;
    }

    public boolean isEmpty()
    {
        boolean empty=(value==null);
        return empty;
    }

    public String toString()
    {
        String description="box"+ value;
        return description;
    }

}
