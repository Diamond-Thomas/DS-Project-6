import java.util.Iterator;
import java.util.Comparator;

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



        //Phase 4
        System.out.println("\n\n\n SEPARATED PHASE 4 \n");


        Comparator<Song> titleComparator =
                (s1, s2) ->
                        s1.getTitle()
                                .compareToIgnoreCase(s2.getTitle());

        Comparator<Song> artistComparator =
                (s1, s2) ->
                        s1.getArtist()
                                .compareToIgnoreCase(s2.getArtist());

        SortedLinkedList byTitle =
                new SortedLinkedList(titleComparator);

        byTitle.add(0, new Song("Scylla", "Jorge Rivera", 506));
        byTitle.add(0, new Song("Halo", "Beyonce", 364));
        byTitle.add(0, new Song("Shape of You", "Ed Sheeran", 653));

        System.out.println("\nSorted By Title:");
        byTitle.display();

        SortedLinkedList byArtist =
                new SortedLinkedList(artistComparator);

        byArtist.add(0, new Song("Scylla", "Jorge Rivera", 506));
        byArtist.add(0, new Song("Halo", "Beyonce", 364));
        byArtist.add(0, new Song("Shape of You", "Ed Sheeran", 653));

        System.out.println("\nSorted By Artist:");
        byArtist.display();
    }
}