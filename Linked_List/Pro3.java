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
	int countNode(){
		int count = 0;
		if(head==null){
			return 0;
		}

		Node temp = head;
		while(temp != null){
			temp = temp.next;
			count++;
		}
		return count;
	}
	
	void deleteFirst(){
		if(head == null){
			System.out.println("Empty Linked List");
		}else{
			head = head.next;
		}

	}

	void deleteLast(){
		Node temp = head;
		if(head == null){
			System.out.println("Empty Linked List");
		}else if(temp.next == null){
			head = null;
		}else{
			int i = 2;
			while(i < countNode()){
				temp = temp.next;
				i++;
			}
			temp.next=null;
		}
	}
	void deleteAtPosition(int Pos){
		if(Pos <= 0 || Pos > countNode()){
			System.out.println("Invalid Position");
			return;
		}

		if(Pos == 1){
			deleteFirst();
		}else if(Pos == countNode()){
			deleteLast();
		}else{
			Node temp = head;
			int i=2;
			while(i < Pos){
				temp = temp.next;
				i++;
			}
			temp.next=temp.next.next;
		}
	}

	void searchNode(int node){
		Node temp = head;
		int position = 0;
		while(temp != null){
		       if(temp.data == node){
			       break;
		       }
		       ++position;
		       temp = temp.next;
		}
		deleteAtPosition(position+1);
	}
}

class Pro3{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
                
		System.out.println("Enter Number of element in Linked List");
		int num = sc.nextInt();

		LinkedList ll = new LinkedList();
		System.out.println("Enter Node value in Linked List : ");
		for(int i=1; i<=num; i++){
			ll.addLast(sc.nextInt());
		}
		
		System.out.println("Enter value to delete 1st occurance");
		int val = sc.nextInt();

		ll.searchNode(val);	
		ll.printLinkedList();
	}
}



