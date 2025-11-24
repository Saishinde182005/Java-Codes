import java.util.*;

class Queue{
	int front = -1;
	int rear = -1;
	int[] queueArr;
	int maxSize;

	Queue(int maxSize){
		this.maxSize = maxSize;
		queueArr = new int[maxSize];
	}

	boolean empty(){
		if(front == -1)
			return true;
		else
			return false;
	}

	void enQueue(int data){
		if(rear == maxSize-1){
			System.out.println("Queue is Full");
			return;
		}
		
		if(front == -1){
			front++;
			rear++;
			queueArr[rear] = data;
		}else{
			rear++;
			queueArr[rear] = data;
		}
	}

	int deQueue(){
		int val = queueArr[front];
		
		if(front == rear){
			front = rear = -1;
		}else{
			front++;
		}

		return val;
	}

	int front(){
		return queueArr[front];
	}

	int rear(){
		return queueArr[rear];
	}

	void printQueue(){
		for(int i=front; i<=rear; i++){
			System.out.print(queueArr[i]+" ");
		}
		System.out.println();
	}
}

class ArrayQueue {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of Queue");
		int size = sc.nextInt();

		Queue que = new Queue(size);
		char ch;
		
		do{
			System.out.println("Queue using Array : ");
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
