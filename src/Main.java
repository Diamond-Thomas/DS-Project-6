import java.util.Iterator;

public class Main {

    public static void main(String[] args) {

        SinglyLinkedList playlist = new SinglyLinkedList();

        playlist.addLast(new Song("Scylla", "Jorge Rivera", 506));
        playlist.addLast(new Song("Halo", "Beyonce", 364));
        playlist.addLast(new Song("Shape of you", "Ed Sheeran", 653));

        System.out.println("Playlist:");

        for (Song song : playlist) {
            System.out.println(song);
        }

        Iterator<Song> iterator = playlist.iterator();

        while (iterator.hasNext()) {

            Song song = iterator.next();

            if (song.getTitle().equals("Halo")) {
                iterator.remove();
            }
        }

        System.out.println("\nPlaylist after removing Halo:");

        playlist.display();
    }
}