public class StudentList {

    Node head;

    // Insert node at end
    public void insert(int data) {

        Node node = new Node(data); // Create New Node

        // Add first node
        if (head == null) {
            head = node;
            return;
        }

        // Traverse until list end
        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        // Add new node to end
        temp.next = node;
    }

    // Print all nodes
    public void traverse() {

        // System.out.println(head.data);
        // System.out.println(head.next.data);
        // System.out.println(head.next.next.data);
        // System.out.println(head.next.next.next.data);

        // Node temp;
        // temp = head; // head
        // System.out.println(temp.data);
        // temp = temp.next; // head.next
        // System.out.println(temp.data);
        // temp = temp.next; // head.next.next
        // System.out.println(temp.data);
        // temp = temp.next; // head.next.next.next
        // System.out.println(temp.data);

        // Check empty list
        if (head == null) {
            System.out.println("Empty List");
            return;
        }

        // Start from first node
        Node temp = head;

        // Print until last node
        while (temp.next != null) {
            System.out.print(temp.data + ",");
            temp = temp.next;
        }

        // Print last node
        System.out.println(temp.data);
    }

    // Insert node at beginning
    public void insertAtBeginning(int data) {

        Node node = new Node(data); // Create New Node

        // New node points to current head
        node.next = head;

        // Move head to new node
        head = node;
    }

    // Delete first node
    public void deleteFromBeginning() {

        // Check empty list
        if (head == null) {
            return;
        }

        // Move head to next node
        head = head.next;
    }

    // Delete last node
public class Main {
    public static void main(String[] args) {
        StudentList l = new StudentList();
        l.insert(10);
        l.insert(20);
        l.insert(30);
        l.insert(40);
      
    
        l.traverse();

        l.delete(60);

        l.traverse();

    }
}

    public void deleteFromEnd() {

        // Check empty list
        if (head == null) {
            return;
        }

        // Check only one node
        if (head.next == null) {
            head = null;
            return;
        }

        // Traverse to second last node
        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        // Remove last node
        temp.next = null;
    }

    // Search data
    public boolean search(int data) {

        // Check empty list
        if (head == null) {
            return false;
        }

        // Start from first node
        Node temp = head;

        // Traverse entire list
        while (temp != null) {

            // Data found
            if (temp.data == data) {
                return true;
            }

            temp = temp.next;
        }

        // Data not found
        return false;
    }

    // Search data and return position
    public int searchAt(int data) {

        // Check empty list
        if (head == null) {
            return -1;
        }

        Node temp = head;
        int position = 0;

        // Traverse entire list
        while (temp != null) {

            // Data found
            if (temp.data == data) {
                return position;
            }

            temp = temp.next;
            position++;
        }

        // Data not found
        return -1;
    }

    // Insert node at given position
    public void insertAt(int index, int data) {

        // Insert at first position
        if (index == 0) {
            insertAtBeginning(data);
            return;
        }

        // Check empty list
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        // Traverse to previous node
        Node temp = head;
        int count = 0;

        while (temp != null && count < index - 1) {
            temp = temp.next;
            count++;
        }

        // Invalid position
        if (temp == null) {
            System.out.println("Invalid Position");
            return;
        }

        // Create new node
        Node node = new Node(data);

        // Connect new node
        node.next = temp.next;
        temp.next = node;
    }

    // Delete node by data
    public void delete(int data) {

        // Check empty list
        if (head == null) {
            return;
        }

        // Delete first node
        if (head.data == data) {
            head = head.next;
            return;
        }

        // Traverse to previous node
        Node temp = head;

        while (temp.next != null && temp.next.data != data) {
            temp = temp.next;
        }

        // Data not found
        if (temp.next == null) {
            return;
        }

        // Remove node
        temp.next = temp.next.next;
    }

    // Delete node at given position
    public void deleteAt(int index) {

        // Check empty list
        if (head == null) {
            return;
        }

        // Delete first node
        if (index == 0) {
            head = head.next;
            return;
        }

        // Traverse to previous node
        Node temp = head;
        int count = 0;

        while (temp != null && count < index - 1) {
            temp = temp.next;
            count++;
        }

        // Invalid position
        if (temp == null || temp.next == null) {
            System.out.println("Invalid Position");
            return;
        }

        // Remove node
        temp.next = temp.next.next;
    }

}