import java.util.Iterator;

public class LinkedPositionListTest {
    public static void main(String[] args) {
        LinkedPositionList<String> myList = new LinkedPositionList<>();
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
        
        //test Iterator remove 
        Iterator<Position<String>> IterList = myList.iterator();
        while (IterList.hasNext()) {
            Position<String> pos = IterList.next();
            if (pos.getElement().equals("Banana")) {
                myList.remove(pos);
            }
        }
        System.out.println(myList);
        IterList = myList.iterator();
        while (IterList.hasNext()) {
            Position<String> pos = IterList.next();
            if (pos.getElement().equals("Fig")) {
                myList.remove(pos);
            }
        }
        System.out.println(myList);
    }
}
