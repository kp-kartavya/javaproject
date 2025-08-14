package linkedList;

public class LinkedListTest {
	public static void main(String[] args) {
		System.out.println("Linked List Test !!!");
		LinkedList ll = new LinkedList();
		ll.create(1);
		ll.create(2);
		ll.create(3);
		
//		ll.insertAtTheBeginning(10);
//		ll.insertAtTheEnd(20);
//		ll.insertInTheMiddle(5, 30);
		
//		ll.reverse();
		
//		ll.removeFromBeginning();
		
//		ll.removeMatchingNode(3);
		
//		ll.clearList();
		
		ll.traverse();
		
		ll.findNthNodeFromEnding(2);
		

	}
}
