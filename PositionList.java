public interface PositionList<E> {
    boolean isEmpty();
    int size();
    Position<E> first();
    Position<E> Last();
    Position<E> Before(Position<E> p);
    Position<E> After(Position<E> p);
    void addFirst(E e);
    void addLast(E e);
    void addBefore(Position<E> p, E e);
    void addAfter(Position<E> p, E e);
    void set(Position<E> p, E e);
    void remove(Position<E> p);
}
