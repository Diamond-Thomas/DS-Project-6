import java.util.Iterator;

public class SinglyLinkedList implements Iterable<Song> {

    protected class Node {
        Song data;
        Node next;

        public Node(Song data) {
            this.data = data;
            this.next = null;
        }
    }

    protected Node head;

    public void addLast(Song song) {
        Node newNode = new Node(song);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    public void display() {
        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public Song get(int index) {

        if (index < 0) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;
        int currentIndex = 0;

        while (current != null) {

            if (currentIndex == index) {
                return current.data;
            }

            current = current.next;
            currentIndex++;
        }

        throw new IndexOutOfBoundsException();
    }

    public void add(int index, Song song) {

        if (index < 0) {
            throw new IndexOutOfBoundsException();
        }

        Node newNode = new Node(song);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;
        int currentIndex = 0;

        while (current != null && currentIndex < index - 1) {
            current = current.next;
            currentIndex++;
        }

        if (current == null) {
            throw new IndexOutOfBoundsException();
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    @Override
    public Iterator<Song> iterator() {

        return new Iterator<Song>() {

            private Node current = head;
            private Node previous = null;
            private Node lastReturned = null;
            private Node beforeLastReturned = null;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Song next() {

                beforeLastReturned = previous;
                lastReturned = current;

                Song song = current.data;

                previous = current;
                current = current.next;

                return song;
            }

            @Override
            public void remove() {

                if (lastReturned == null) {
                    throw new IllegalStateException();
                }

                if (beforeLastReturned == null) {
                    head = head.next;
                } else {
                    beforeLastReturned.next = lastReturned.next;
                }

                lastReturned = null;
            }
        };
    }
}