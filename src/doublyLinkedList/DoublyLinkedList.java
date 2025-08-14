package doublyLinkedList;

public class DoublyLinkedList {
	private DLLNode head;

	public void create(int data) {
		DLLNode temp, q;
		temp = createNewNode(data);

		if (head == null)
			head = temp;
		else {
			temp = head;

			while (temp.getNext() != null) {
				temp = temp.getNext();
			}
			q = createNewNode(data);
			temp.setNext(q);
			q.setPrev(temp);
		}
	}

	private DLLNode createNewNode(int data) {
		DLLNode node = new DLLNode();
		node.setData(data);
		return node;
	}

	public void insertAtBeginning(int data) {
		DLLNode node = createNewNode(data);
		head.setPrev(node);
		node.setNext(head);
		head = node;
	}

	public void insertAfter(int position, int data) {
		if (head == null)
			head = createNewNode(data);
		else if (position == 0)
			insertAtBeginning(data);
		else {
			DLLNode temp = head;
			for (int i = 1; i < position; i++)
				temp = temp.getNext();
			DLLNode node = createNewNode(data);
			node.setNext(temp.getNext());
			node.setPrev(temp);
			node.getNext().setPrev(node);
			temp.setNext(node);
		}
	}

	public void traverse() {
		DLLNode temp = head;
		while (temp != null) {
			System.out.println(temp.getData());
			temp = temp.getNext();
		}
	}

	public void insertAtEnd(int data) {
		DLLNode node = createNewNode(data);

		if (head == null) {
			head = node;
			return;
		}
		else {
			DLLNode temp = createNewNode(data);
			temp = head;
			while (temp.getNext() != null)
				temp = temp.getNext();
			
			temp.setNext(node);
			node.setPrev(temp);
		}
	}
	
	public void createCircular(int data) {
	    DLLNode node = createNewNode(data);

	    if (head == null) {
	        head = node;
	        head.setNext(head);  // next points to itself
	        head.setPrev(head);  // prev points to itself
	    } else {
	        DLLNode last = head.getPrev(); // last node in circular list
	        last.setNext(node);  // old last → new node
	        node.setPrev(last);  // new node ← old last
	        node.setNext(head);  // new node → head
	        head.setPrev(node);  // head ← new node
	    }
	}
}
