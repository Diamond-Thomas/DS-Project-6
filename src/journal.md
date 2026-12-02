### What did you accomplish in this phase? In your own words, how does a linked list “store” its elements differently than an array?

I created a Song class and a SinglyLinkedList class  and I created addLast() to add songs to the playlist and display() to print every song out. Then I tested it on three different random songs. A linked list stores it's elements in nodes connected by references that each node has pointing to the next node in the list. While An array uses indexes to go straight to an item instead of tracking down through nodes.

### Describe the process of “unlinking” a node. What happens to the pointers when remove() is called, and how does the iterator ensure it doesn’t lose its place in the list?

When a node is removed it is skipped over in the chain so when the remove() is called the pointer points not to the next nod but to the next, next node. My iterator keeps track of the node it returned, the node before it, and the next node it should visit so when remove() runs, it already knows which links need to be updated and where to continue going after.

### Compare the time complexity (Big O) of inserting an element into the middle of a linked list versus an array-based list. Which is more “expensive” in terms of operations, and why?

Inserting into the middle of a linked list and an array-based list are both O(n) time complexities. Arrays are generally more "expensive" because multiple elements may need to be moved while a linked list only updates pointers.

### What is the benefit of using a separate SortedLinkedList class that takes a Comparator in the constructor rather than having a single list with a addSorted method? How does this approach improve the flexibility of your code?

Using a separate SortedLinkedList class makes the code more flexible because different sorting rules can be provided through a Comparator. This lets the same list implementation sort songs by title, artist, or other things without changing the lists code.

### What bugs or unexpected behaviors did you encounter while testing your linked list? If you used an AI tutor, what did it suggest, and how did that change your understanding of how pointers work?

While testing my linked list I did not encounter any major bugs.