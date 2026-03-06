package inheritance;

public class TestList {
    public static void main(String[] args) {
        ListClass listObj = new ListClass();
        listObj.insertAtBegin(10);
        listObj.displayList();
        listObj.insertAtPosition(10, 20);
        listObj.displayList();
        listObj.insertAtBegin(40);
        listObj.displayList();
        listObj.insertAtBegin(50);
        listObj.displayList();
        listObj.insertAtPosition(20, 30);
        listObj.displayList();
        listObj.insertAtEnd(60);
        listObj.displayList();

        listObj.deleteAtBegin();
        listObj.displayList();
        listObj.deleteAtEnd();
        listObj.displayList();

    }
}
