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



        // Phase 5 Testings

        System.out.println("\n\n===== PHASE 5 TESTING =====");

        // Test 1: Add to Empty List
        System.out.println("\nTest 1: Add to Empty List");

        SinglyLinkedList emptyList = new SinglyLinkedList();

        emptyList.addLast(new Song("Test Song", "Test Artist", 100));

        emptyList.display();


        // Test 2: Remove First Element
        System.out.println("\nTest 2: Remove First Element");

        SinglyLinkedList removeFirst = new SinglyLinkedList();

        removeFirst.addLast(new Song("A", "Artist", 100));
        removeFirst.addLast(new Song("B", "Artist", 100));
        removeFirst.addLast(new Song("C", "Artist", 100));

        Iterator<Song> firstIterator = removeFirst.iterator();

        firstIterator.next(); // A
        firstIterator.remove();

        removeFirst.display();


        // Test 3: Remove Last Element
        System.out.println("\nTest 3: Remove Last Element");

        SinglyLinkedList removeLast = new SinglyLinkedList();

        removeLast.addLast(new Song("A", "Artist", 100));
        removeLast.addLast(new Song("B", "Artist", 100));
        removeLast.addLast(new Song("C", "Artist", 100));

        Iterator<Song> lastIterator = removeLast.iterator();

        while (lastIterator.hasNext()) {

            Song song = lastIterator.next();

            if (song.getTitle().equals("C")) {
                lastIterator.remove();
            }
        }

        removeLast.display();


        // Test 4: Insert at Index 0
        System.out.println("\nTest 4: Insert at Index 0");

        SinglyLinkedList insertAtZero = new SinglyLinkedList();

        insertAtZero.addLast(new Song("B", "Artist", 100));
        insertAtZero.addLast(new Song("C", "Artist", 100));
        insertAtZero.add(0, new Song("A", "Artist", 100));

        insertAtZero.display();
    }
}