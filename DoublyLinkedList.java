public class DoublyLinkedList <T> {
    private Node Head;
    private Node Tail;
    private int length = 0;

    private class Node {
        T data;
        Node next;
        Node prev;

        Node (T data) {
            this.data = data;
        }
    }

    public void addHead (T data) {
        Node temp = new Node(data);
        if (length == 0) {
            temp.next = temp.prev = null;
            Head = Tail = temp;
        } else {
            temp.next = Head;
            temp.prev = null;
            Head.prev = temp;
            Head = temp;
        }
        length++;
    }

    public void addTail (T data) {
        Node temp = new Node(data);
        if (length == 0) {
            temp.next = temp.prev = null;
            Head = Tail = temp;
        } else {
            temp.next = null;
            temp.prev = Tail;
            Tail.next = temp;
            Tail = temp;
        }
        length++;
    }

    public void addAt(int idx, T data) {
        if (idx < 0 || idx > length) {
            throw new IndexOutOfBoundsException("Index " + idx + " out of bounds");
        }

        if (length == 0 || idx == 0) {
            addHead(data);
        } else if (idx == length) {
            addTail(data);
        } else {
            Node temp = new Node(data);
            Node current = Head;
            for (int i = 0; i < (idx - 1); i++) {
                current = current.next;
            }
            temp.next = current.next;
            temp.prev = current;
            temp.next.prev = temp;
            current.next = temp;
            length++;
        }
    }

    public void removeHead() {
        if (!isEmpty()) {
            if (length == 1) {
                Head = Tail = null;
            } else {
                Head = Head.next;
                Head.prev = null;
            }
            length--;
        }
    }

    public void removeTail() {
        if (!isEmpty()) {
            if (length == 1) {
                Head = Tail = null;
            } else {
                Tail = Tail.prev;
                Tail.next = null;
            }
            length--;
        }
    }

    public void removeAt(int idx) {
        if (idx < 0 || idx >= length) {
            throw new IndexOutOfBoundsException("Index " + idx + " out of bounds");
        }

        if (!isEmpty()) {
            if (idx == 0) {
                removeHead();
            } else if (idx == (length - 1)) {
                removeTail();
            } else {
                Node current = Head;
                for (int i = 0; i < (idx - 1); i++) {
                    current = current.next;
                }
                current.next = current.next.next;
                current.next.prev = current;
                length--;
            }
        }
    }

    public T getAt(int idx) {
        if (isEmpty() || idx < 0 || idx >= length)
            throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds.");

        Node current = Head;
        for (int i = 0; i < idx; i++) {
            current = current.next;
        }
        return current.data;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public int size() {
        return length;
    }

    public void clear() {
        Node current = Head;
        while (current != null) {
            Node next = current.next;
            current.next = null;
            current.prev = null;
            current = next;
        }
        Head = Tail = null;
        length = 0;
    }

}
