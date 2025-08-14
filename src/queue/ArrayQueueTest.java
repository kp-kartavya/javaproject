package queue;

public class ArrayQueueTest {
	public static void main(String[] args) throws Exception {
		System.out.println("Credit Score !!!");
		ArrayQueue queue = new ArrayQueue(5);
		queue.enQueue(10);
		queue.enQueue(20);
		queue.enQueue(30);
		queue.enQueue(40);
		queue.enQueue(50);

		System.out.println(queue.deQueue());
		queue.enQueue(60);
		System.out.println(queue.peek());
	}
}
