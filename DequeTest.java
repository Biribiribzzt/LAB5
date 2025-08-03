public class DequeTest {
    public static void main(String[] args) {
        Deque<Integer> deque = new Deque<>();

        System.out.println(deque.isEmpty()); 
        deque.addFirst(10);
        deque.addFirst(20);
        deque.addLast(30);
        deque.addLast(40);
        System.out.println(deque);
        deque.removeFirst();
        System.out.println(deque);
        deque.removeLast();
        System.out.println(deque);
        System.out.println("Deque size: " + deque.size());
        System.out.println("First element: " + deque.first());
        System.out.println("Last element: " + deque.last());    
        System.out.println(deque);
        System.out.println(deque.isEmpty()); 
    }
}
