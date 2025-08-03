
public class Deque<E> {
    private DoublyLinkedList<E> list;

    public Deque() {
        list = new DoublyLinkedList<>();
    }

  
    public int size() {
        return list.size();
    }

 
    public boolean isEmpty() {
        return list.isEmpty();
    }

   
    public E first() {
        return list.getFirst();
    }

   
    public E last() {
        return list.getLast();
    }

    
    public void addFirst(E e) {
        list.addFirst(e);
    }

    
    public void addLast(E e) {
        list.addLast(e);
    }

    
    public E removeFirst() {
        return list.removeFirst();
    }

   
    public E removeLast() {
        return list.removeLast();
    }

    public String toString() {
        return list.toString();
    }
    
}
