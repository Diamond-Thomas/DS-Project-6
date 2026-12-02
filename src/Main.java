import java.util.Iterator;

public class Main {

    public static void main(String[] args) {

        SinglyLinkedList playlist = new SinglyLinkedList();

        playlist.addLast(new Song("Scylla", "Jorge Rivera", 506));
        playlist.addLast(new Song("Halo", "Beyonce", 364));
        playlist.addLast(new Song("Shape of You", "Ed Sheeran", 653));

        System.out.println("Original Playlist:");

        playlist.display();

        playlist.add(1, new Song("Counting Stars", "OneRepublic", 367));

        System.out.println("\nPlaylist After Insertion:");

        playlist.display();

        System.out.println("\nSong at index 2:");

        System.out.println(playlist.get(2));

        Iterator<Song> iterator = playlist.iterator();

        while (iterator.hasNext()) {

            Song song = iterator.next();

            if (song.getTitle().equals("Halo")) {
                iterator.remove();
            }
        }

        System.out.println("\nPlaylist After Removing Halo:");

        playlist.display();
    }
}