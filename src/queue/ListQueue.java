package queue;

public class ListQueue {
	private ListNode front, rear;
	private int size;

	public boolean isEmpty() {
		return (size == 0);
	}

	public int size() {
		return size;
	}

	public void enQueue(int data) {
		ListNode node = new ListNode();
		node.setData(data);
		System.out.println("Adding data " + data);
		if (isEmpty())
			front = node;
		else
			rear.setNext(node);

		rear = node;
		size++;
	}

	public int deQueue() throws Exception {
		if (isEmpty())
			throw new Exception("Queue is Empty !!");
		int data = front.getData();
		front = front.getNext();
		size--;

		if (isEmpty())
			rear = null;

		return data;
	}
	
	public int peek() throws Exception {
	    if (isEmpty())
	        throw new Exception("Queue is Empty !!");
	    return front.getData();
	}
}
