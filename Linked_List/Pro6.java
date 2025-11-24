import java.util.*;

class Node{

	int data;
	Node next = null;

	Node(int data){
		this.data = data;
	}
}

class LinkedList{
	Node head = null;
	void addLast(int data){
		Node newNode = new Node(data);

		if(head == null){
			head = newNode;
		}else{
			Node temp = head;
			while(temp.next != null){
				temp = temp.next;
			}
			temp.next = newNode;
		}
	}
	
	void printLinkedList(){
		if(head==null){
			System.out.println("Linked List is Empty");
		}else{
			Node temp = head;
			while(temp.next != null){
				System.out.print(temp.data+"->");
				temp=temp.next;
			}
			System.out.println(temp.data);
		}
	}

	void mergeLinkedList(Node head1, Node head2){
		Node temp1 = head1;
		Node temp2 = head2;
		while(temp1 != null && temp2 != null){
			if(temp1.data < temp2.data){
				addLast(temp1.data);
				temp1 = temp1.next;
			}else{
				addLast(temp2.data);
				temp2 = temp2.next;
			}
		}
		
		while(temp1 != null){
			addLast(temp1.data);
			temp1 = temp1.next;
		}
		
		while(temp2 != null){
			addLast(temp2.data);
			temp2 = temp2.next;
		}

		printLinkedList();

	}
}

class Pro6{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
                
		System.out.println("Enter Number of element in 1st Linked List");
		int num1 = sc.nextInt();

		LinkedList ll1 = new LinkedList();
		System.out.println("Enter Node value in 1st Linked List : ");
		for(int i=1; i<=num1; i++){
			ll1.addLast(sc.nextInt());
		}
	 
		System.out.println("Enter Number of element in 2nd Linked List");
		int num2 = sc.nextInt();

		LinkedList ll2 = new LinkedList();
		System.out.println("Enter Node value in 2nd Linked List : ");
		for(int i=1; i<=num2; i++){
			ll2.addLast(sc.nextInt());
		}

		LinkedList ll3 = new LinkedList();
		ll3.mergeLinkedList(ll1.head, ll2.head);

	}
}



