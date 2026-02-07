import java.util.ArrayList;
public class Queue<T> {
    ArrayList<T> list;

    Queue(){
        this.list = new ArrayList<>();
    }

    public void enqueue(T element){
        list.add(element);
    }; // enqueue element in the queue.

    public T dequeue(){
        return list.remove(0);
    };  // remove and return the earliest element from the queue. 

    public T poll(){
        return list.get(0);
    }; //returns the earliest element without removing it. 

    int size(){
        return list.size();
    };  // returns the size of the queue.  

}