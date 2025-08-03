import java.util.Iterator;

public class DoublyLinkedListIteratorTest {
    public static void main(String[] args) {

        DoublyLinkedList<String> myList = new DoublyLinkedList<>();

        myList.addFirst("Apple");
        myList.addFirst("Banana");
        myList.addFirst("Cherry");
        myList.addFirst("Date");
        System.out.println(myList);

        myList.addLast("Elderberry");
        myList.addLast("Fig");
        myList.addLast("Grape");
        myList.addLast("Honeydew");
        System.out.println(myList);
        
        myList.addbetween("Kiwi", 2, 5);
        myList.addbetween("Lemon", 5, 6);
        System.out.println(myList);
       
        myList.removeFirst();
        myList.removeLast();
        System.out.println(myList);
        
        System.out.println("Size of the list: " + myList.size());
        System.out.println("Is the list empty? " + myList.isEmpty());
        System.out.println("First element: " + myList.getFirst());
        System.out.println("Last element: " + myList.getLast());    
        System.out.println("Element at index 2: " + myList.get(2));
        System.out.println(myList);

        //test Iterator remove 
        Iterator<String> IterList = myList.iterator();
        while (IterList.hasNext()) {
            if (IterList.next().equals("Banana")) {
                IterList.remove(); 
            }
        }
        System.out.println(myList);
        IterList = myList.iterator();
        while (IterList.hasNext()) {
            if (IterList.next().equals("Fig")) {
                IterList.remove(); 
            }
        }
        System.out.println(myList);

        System.out.println("\nTesting iterator.remove() functionality:");


    }
}