package CirucleLinkedList;

public class Main {

    public static void main(String[] args) {

        DoublyLinkedList list = new DoublyLinkedList();

        // Insert
        list.insertAtBeginning(20);
        list.insertAtBeginning(10);
        list.insertAtEnd(30);
        list.insertAtEnd(40);

        // Display Forward
        System.out.println("Forward:");
        list.displayForward();

        // Display Backward
        System.out.println("Backward:");
        list.displayBackward();

        // Insert After
        list.insertAfter(20, 25);
        System.out.println("After Insert:");
        list.displayForward();

        // Delete
        list.deleteValue(25);
        System.out.println("After Delete:");
        list.displayForward();

        // Search
        System.out.println("Search 30: " + list.search(30));

        // Count
        System.out.println("Count: " + list.count());

        // Delete First
        list.deleteFromBeginning();

        // Delete Last
        list.deleteFromEnd();

        System.out.println("Final List:");
        list.displayForward();
    }
}
