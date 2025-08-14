package doublyLinkedList;


public class DLLTest {
	public static void main(String[] args) {
		System.out.println("Doubly Linked List Test !!!");
		DoublyLinkedList dll = new DoublyLinkedList();
		dll.create(10);
		dll.create(20);
		dll.create(30);
		
		dll.insertAtBeginning(400);
		dll.insertAfter(2, 500);
		
		dll.insertAtEnd(600);
		dll.traverse();
	}
}
