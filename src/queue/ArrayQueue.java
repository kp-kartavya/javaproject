package queue;

public class ArrayQueue {
	private int[] queue;
	int size, capacity, front, rear;

	public ArrayQueue(int capacity) {
		queue = new int[capacity];
		this.capacity = capacity;
		size = 0;
		front = 0;
		rear = 0;
	}

	public boolean isEmpty() {
		return (size == 0);
	}

	public boolean isFull() {
		return (size == capacity);
	}

	public void enQueue(int data) throws Exception {
		if (isFull())
			throw new Exception("Queue is Full !!");
		if (rear == capacity)
			rear = 0;
		System.out.println("Adding data " + data + " at " + rear);
		queue[rear] = data;
		rear = (rear + 1) % capacity;
		size++;
	}

	public int deQueue() throws Exception {
		if (isEmpty())
			throw new Exception("Queue is Empty!!");
		else {
			System.out.println("Data deleted at " + front);
			size--;
			int data = queue[front];
			front = (front + 1) % capacity;
			return data;
		}
	}
	
	public int peek() throws Exception {
		if (isEmpty())
			throw new Exception("Queue is Empty!! Peek() - method is used to look at the element at the front");
		return queue[front];
	}
}
