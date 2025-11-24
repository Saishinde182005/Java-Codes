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

	void revLinkedList(){
		Node current = head;
		Node prev = null;
		Node next = null;

		while(current != null){
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		head = prev;
	}
}

class Pro7{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
                
		System.out.println("Enter Number of element in Linked List");
		int num = sc.nextInt();

		LinkedList ll = new LinkedList();
		System.out.println("Enter Node value in Linked List : ");
		for(int i=1; i<=num; i++){
			ll.addLast(sc.nextInt());
		}
		
		ll.revLinkedList();

		ll.printLinkedList();

	}
}



