public class Main {
    static void main() {
        SinglyLinkedList playlist = new SinglyLinkedList();

        playlist.addLast(new Song("Scylla", "Jorge Rivera", 506));
        playlist.addLast(new Song("Halo", "Beyonce", 364));
        playlist.addLast(new Song("Shape of you", "Ed Sheeran", 653));

        System.out.println("Playlist:");
        playlist.display();
    }
}
