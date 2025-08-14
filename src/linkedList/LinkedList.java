package linkedList;

public class LinkedList {
	private ListNode head;

	public void create(int data) {
		ListNode newNode = new ListNode();
		newNode.setData(data);
		newNode.setNext(null);

		if (head == null)
			head = newNode;
		else {
			ListNode temp = head;
			while (temp.getNext() != null) {
				temp = temp.getNext();
			}
			temp.setNext(newNode);
		}
	}

	private ListNode createNewNode(int data) {
		ListNode newNode = new ListNode();
		newNode.setData(data);
		newNode.setNext(null);
		return newNode;
	}

	public void traverse() {
		ListNode currentNode = head;
		while (currentNode != null) {
			System.out.println(currentNode.getData());
			System.out.println(currentNode.getNext());
			currentNode = currentNode.getNext();
		}
	}

	public void insertAtTheBeginning(int data) {
		ListNode newNode = createNewNode(data);
		newNode.setNext(head);
		head = newNode;
	}

	public void insertAtTheEnd(int data) {
		ListNode newNode = createNewNode(data);
		if (head == null)
			head = newNode;
		else {
			ListNode temp = head;
			while (temp.getNext() != null) {
				temp = temp.getNext();
			}
			temp.setNext(newNode);
		}
	}

	public void insertInTheMiddle(int position, int data) {
		ListNode newNode = createNewNode(data);

		if (head == null)
			head = newNode;
		else if (position == 0) {
			ListNode temp = newNode;
			temp.setNext(head);
			head = temp;
		} else {
			ListNode temp = head;
			for (int i = 1; i < position; i++)
				temp = temp.getNext();
			newNode.setNext(temp.getNext());
			temp.setNext(newNode);
		}
	}

	public void reverse() {
		ListNode prevNode = null, nextNode = null;

		while (head != null) {
			nextNode = head.getNext();
			head.setNext(prevNode);
			prevNode = head;
			head = nextNode;
		}
		head = prevNode;
	}

	public boolean hasLoop() {
		ListNode slowPtr = head, fastPtr = head;
		while (slowPtr != null && fastPtr != null && fastPtr.getNext() != null) {
			slowPtr = slowPtr.getNext();
			fastPtr = fastPtr.getNext().getNext();
			if (slowPtr == fastPtr) {
				return true;
			}
		}

		return false;
	}

	public void removeFromBeginning() {
		ListNode temp = head;
		if (temp != null) {
			head = temp.getNext();
			temp.setNext(null);
		}
	}

	public void removeMatchingNode(int data) {
		ListNode p = head;
		if (head.getData() == data) {
			p = head;
			head = p.getNext();
			return;
		}
		ListNode q = head;
		while (q.getNext() != null) {
			if (q.getNext().getData() == data) {
				p = q.getNext();
				q.setNext(p.getNext());
				return;
			}
			q = q.getNext();
		}

	}

	public void clearList() {
		head = null;
	}

	public ListNode findNthNodeFromEnding(int k) {
		ListNode fast = head, slow = head; // nthNode, temp respectively

		for (int i = 1; i < k; i++) {
			if (fast == null)
				return null;
			fast = fast.getNext();
		}

		while (fast != null) {
			slow = slow.getNext();
			fast = fast.getNext();
		}

		System.out.println(k + " node is : " + slow.getData());
		return slow;
	}
}
