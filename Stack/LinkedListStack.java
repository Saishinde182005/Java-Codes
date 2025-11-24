import java.util.*;

class Node {
	int data;
	Node next = null;

	Node(int data){
		this.data = data;
	}
}

class Stack{

	Node top = null;     //same as head

	boolean empty(){
		if(top == null){
			return true;
		}else{
			return false;
		}
	}

	void printStack(){
		if(top == null){
			System.out.print("Stack is empty");
		}else{
			Node temp = top;
			System.out.print("[ ");
			while(temp.next != null){
				System.out.print(temp.data+" ");
				temp = temp.next;
			}
			System.out.print(temp.data + " ]");
		}
		System.out.println();
	}

	void push(int data){
		Node newNode = new Node(data);
		if(top == null){
			top = newNode;
		}else{
			newNode.next = top;
			top = newNode;
		}
	}

	void pop(){
		if(empty()){
			System.out.println("Stack is Empty");
		}else if(top.next == null){
			System.out.println(top.data+" popped");
			top = null;
		}else{
			System.out.println(top.data+" popped");
			top = top.next;
		}
	}

	void peek(){
		if(empty()){
			System.out.println("Stack is empty");
		}else{
			System.out.println("Peek Ele : "+top.data);
		}
	}

	int size(){
		Node temp = top;
		int count = 0;
		while(temp != null){
			count++;
			temp = temp.next;
		}
		return count;
	}
}	

class LinkedListStack {

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		Stack ll = new Stack();

		char ch;

		do{
			System.out.println("1. PrintStack");
			System.out.println("2. Push");
			System.out.println("3. Pop");
			System.out.println("4. Peek");
			System.out.println("5. empty");
			System.out.println("6. size");

			System.out.println("Enter Your Choice");
			int choice = sc.nextInt();

			switch(choice){

				case 1 :
					ll.printStack();
					break;

				case 2 :
					System.out.println("Enter data");
					ll.push(sc.nextInt());
					break;

				case 3 :
					ll.pop();
					break;
				
				case 4:
					ll.peek();
					break;

				case 5:
					System.out.println(ll.empty());
					break;
				
				case 6:
					int stacksize = ll.size();
					if(ll.empty()){
						System.out.println("Stack is empty ");
					}else{
						System.out.println("size : "+stacksize);
					}
					break;
				
				default :
					System.out.println("Invalid Choice");

			}
			System.out.println("Do you want to continue");
			ch = sc.next().charAt(0);
		
		}while(ch == 'y' || ch == 'Y');
	}

}
