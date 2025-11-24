import java.util.*;

class Node {
	int data;
	Node next = null;

	Node(int data){
		this.data = data;
	}
}

class CirQueueLinkList{

	Node front = null;
	Node rear = null;

	boolean empty(){
		if(front == null)
			return true;
		else
			return false;
	}

	void enQueue(int data){
		Node newNode = new Node(data);

		if(front == null){
			front = newNode;
			rear = newNode;
			newNode.next = newNode;
		}else{
			rear.next = newNode;
			rear = newNode;
			newNode.next = front;
		}
	}

	int deQueue(){
		int data = front.data;
		if(front.next == front){
			front = null;
			rear = null;
		}else{
			front = front.next;
			rear.next = front;
		}
		return data;
	}

	int front(){
		return front.data;
	}

	int rear(){
		return rear.data;
	}

	void printQueue(){
		Node temp = front;
		System.out.print("[ ");
		while(temp.next != front){
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		System.out.println(temp.data+" ]");
	}
}

class CircularLinkedQueue {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		CirQueueLinkList que = new CirQueueLinkList();
		char ch;
		
		do{
			System.out.println("Queue using LinkedList : ");
			System.out.println("1. EnQueue");
			System.out.println("2. DeQueue");
			System.out.println("3. Front");
			System.out.println("4. Rare");
			System.out.println("5. Empty");
			System.out.println("6. PrintQueue");

			System.out.println("Enter Choice");
			int choice = sc.nextInt();

			switch(choice){
				case 1:
					System.out.println("Enter data");
					int data = sc.nextInt();
					que.enQueue(data);
					break;

				case 2:
					if(que.empty()){
						System.out.println("Queue is Empty");
					}else {
						System.out.println(que.deQueue()+" popped");
					}
					break;

				case 3:
					if(que.empty()){
						System.out.println("Queue is Empty");
					}else {
						System.out.println("Front : "+que.front());
					}
					break;

				case 4:
					if(que.empty()){
						System.out.println("Queue is Empty");
					}else {
						System.out.println("Rear : "+que.rear());
					}
					break;

				case 5:
					if(que.empty()){
						System.out.println("Queue is Empty");
					}else {
						System.out.println("Queue is not Empty");
					}
					break;

				case 6:
					if(que.empty())
						System.out.println("Queue is Empty");
					else
						que.printQueue();
					break;

				default:
					System.out.println("Invalid Choice");
			}

			System.out.println("Do you want to continue");
			ch = sc.next().charAt(0);

		}while(ch=='y' || ch=='Y');
	}
}			
