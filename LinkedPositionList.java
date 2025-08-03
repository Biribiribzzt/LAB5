import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedPositionList<E> implements PositionList<E> {
    
    private class Node implements Position<E> {
    private E element;
    private Node prev;
    private Node next;

    public Node(E e, Node p, Node n) {
        element = e;
        prev = p;
        next = n;
    }

    @Override
    public E getElement() throws IllegalStateException {
        if (element == null) {
            throw new IllegalStateException("Position no longer valid");
        }
        return element;
    }
}
    
    private Node head;
    private Node tail;
    private int size;

    private Position<E> positionOf(Node node) {
        if (node == null) {
            return null;
        }
        return node;
    }
    public Iterator<Position<E>> iterator() {
        return new PositionIterator();
    }
    private class PositionIterator implements Iterator<Position<E>> {
        private Node current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Position<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in the list");
            }
            Position<E> pos = positionOf(current);
            current = current.next;
            return pos;
        }
    }
    private Node validate (Position<E> p) {
        if (!(p instanceof Node)) {
            throw new IllegalArgumentException("Invalid position type");
        }
        Node node = (Node) p;
        if (node.prev == null && node != head) {
            throw new IllegalStateException("Position no longer valid");
        }
        if (node.next == null && node != tail) {
            throw new IllegalStateException("Position no longer valid");
        }
        return node;
    }
    
    public LinkedPositionList() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    @Override
    public Position<E> first() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        return head;
    }
    @Override
    public Position<E> Last() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        return tail;
    }
    @Override
    public int size() {
        return size;
    }
    @Override
    public void addFirst(E e) {
        Node newNode = new Node(e, null, head);
        if (isEmpty()) {
            tail = newNode;
        } else {
            head.prev = newNode;
        }
        head = newNode;
        size++;
    }
    @Override
    public void addLast(E e) {
        Node newNode = new Node(e, tail, null);
        if (isEmpty()) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        size++;
    }
    @Override
    public void addBefore(Position<E> p, E e) {
        Node node = validate(p);
        if (node == head) {
            addFirst(e);
        } else {
            Node newNode = new Node(e, node.prev, node);
            node.prev.next = newNode;
            node.prev = newNode;
            size++;
        }
    }
    @Override
    public void addAfter(Position<E> p, E e) {
        Node node = validate(p);
        if (node == tail) {
            addLast(e);
        } else {
            Node newNode = new Node(e, node, node.next);
            node.next.prev = newNode;
            node.next = newNode;
            size++;
        }
    }
    @Override
    public void set(Position<E> p, E e) {
        Node node = validate(p);
        if (node == null) {
            throw new IllegalStateException("Position no longer valid");
        }
        node.element = e;
    }

    @Override
    public void remove(Position<E> p) {
        Node node = validate(p);
        if (node == null || isEmpty()) {
            throw new IllegalStateException("Position no longer valid or list is empty");
        }
        if (node == head) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }
        } else if (node == tail) {
            tail = tail.prev;
            if (tail != null) {
                tail.next = null;
            } else {
                head = null; 
            }
        } else {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        size--;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node current = head;
        while (current != null) {
            sb.append(current.getElement());
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
    @Override
    public Position<E> Before(Position<E> p) {
        if (isEmpty() || head == null) {
            throw new IllegalStateException("List is empty or no previous element");
        }
        Node node = validate(p);
        if (node.prev == null) {
            throw new IllegalStateException("No previous element");
        }
        return node.prev;
    }   
    @Override
    public Position<E> After(Position<E> p) {
        if (isEmpty() || tail == null) {
            throw new IllegalStateException("List is empty or no next element");
        }
        Node node = validate(p);
        if (node.next == null) {
            throw new IllegalStateException("No next element");
        }
        return node.next;
    }
}
