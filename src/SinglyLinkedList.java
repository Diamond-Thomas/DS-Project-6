public class SinglyLinkedList {

    private class Node {
        Song data;
        Node next;

        public Node(Song data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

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
}
