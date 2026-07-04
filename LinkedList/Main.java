public class Main {

    public static void main(String[] args) {

        StudentList l = new StudentList();

        // Initially
        System.out.println("Initial List");
        l.traverse();

        // Insert at end
        System.out.println("\nInsert at End");
        l.insert(10);
        l.insert(20);
        l.insert(30);
        l.insert(40);
        l.traverse();

        // Insert at beginning
        System.out.println("\nInsert at Beginning");
        l.insertAtBeginning(5);
        l.traverse();

        // Insert at position
        System.out.println("\nInsert 25 at Position 3");
        l.insertAt(3, 25);
        l.traverse();

        // Search
        System.out.println("\nSearch 30");
        System.out.println(l.search(30));

        // Search Position
        System.out.println("\nSearch Position of 30");
        System.out.println(l.searchAt(30));

        // Delete from beginning
        System.out.println("\nDelete From Beginning");
        l.deleteFromBeginning();
        l.traverse();

        // Delete from end
        System.out.println("\nDelete From End");
        l.deleteFromEnd();
        l.traverse();

        // Delete by data
        System.out.println("\nDelete Data 25");
        l.delete(25);
        l.traverse();

        // Delete at position
        System.out.println("\nDelete At Position 1");
        l.deleteAt(1);
        l.traverse();

        // Search unavailable data
        System.out.println("\nSearch 100");
        System.out.println(l.search(100));

        // Search position unavailable data
        System.out.println("\nSearch Position of 100");
        System.out.println(l.searchAt(100));
    }
}