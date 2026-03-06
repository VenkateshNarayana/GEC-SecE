package inheritance;

public class ListClass {
    class Node {
        int data;
        Node next;
    }

    Node head;

    private Node createNode(int data) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        return newNode;
    }

    public void insertAtBegin(int data) {
        Node newNode = createNode(data);
        newNode.next = head;
        head = newNode;
        System.out.println("Node" + data + " Inserted In Begining successfully..");
        return;
    }

    public void insertAtPosition(int data, int newData) {
        if (head == null) {
            System.out.println("List is empty, cannot insert before " + data);
            return;
        }

        // Case 1: target is at head
        if (head.data == data) {
            Node newNode = createNode(newData);
            newNode.next = head;
            head = newNode;
            System.out.println("Node " + newData + " inserted before " + data);
            return;
        }

        // Case 2: target is in middle or at end
        Node prev = head;
        Node curr = head.next;
        while (curr != null && curr.data != data) {
            prev = curr;
            curr = curr.next;
        }

        if (curr == null) {
            System.out.println("Node " + data + " NOT FOUND, cannot insert");
            return;
        }

        Node newNode = createNode(newData);
        newNode.next = curr;
        prev.next = newNode;
        System.out.println("Node " + newData + " inserted before " + data);
    }

    public void insertAtEnd(int data) {
        Node prev = head;
        Node curr = head.next;
        // traverse till end
        while (curr != null) {
            prev = curr;
            curr = curr.next;
        }
        // moved to last perform insertion
        Node newNode = createNode(data);
        newNode.next = curr;
        prev.next = newNode;
        System.out.println("Node " + data + " inserted at end successfully.");
        return;
    }

    public void deleteAtEnd() {
        if (head == null) { // empty list
            System.out.println("List is empty, cannot delete");
            return;
        }

        if (head.next == null) { // only one node
            head = null;
            System.out.println("Last node deleted (list is now empty)");
            return;
        }

        // more than one node: find second-last
        Node prev = head;
        Node curr = head.next;
        // traverse till end
        while (curr != null) {
            prev = curr;
            curr = curr.next;
        }
        // moved to last perform deletion
        System.out.println("prev data=" + prev.data);
        prev.next = null; // break the link
        // curr becomes eligible for GC
        System.out.println("Last node deleted successfully");
        return;
    }

    public void deleteAtBegin() {
        if (head == null) { // empty list
            System.out.println("List is empty, cannot delete");
            return;
        }

        if (head.next == null) { // only one node
            head = null;
            System.out.println("First node deleted (list is now empty)");
            return;
        }

        // more than one node: move head to next node
        head = head.next;
        System.out.println("Node deleted from begining successfully");
        // curr becomes eligible for GC
        return;
    }

    public void displayList() {
        Node temp = head;
        System.out.printf("\nMyList[");
        while (temp != null) {
            System.out.printf("%d->", temp.data);
            temp = temp.next;
        }
        System.out.println("NULL]");
    }
}
