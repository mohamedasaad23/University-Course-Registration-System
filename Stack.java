public class Stack<T> {
    private DoublyLinkedList<T> List;

    public Stack() {
        List = new DoublyLinkedList<>();
    }

    public void push(T data) {
        List.addHead(data);
    }

    public T pop() {
        T current = List.getAt(0);
        List.removeAt(0);
        return current;
    }

    public T top() {
        return List.getAt(0);
    }

    public boolean isEmpty() {
        return List.size() == 0;
    }

    public void clear() {
        List.clear();
    }
}
