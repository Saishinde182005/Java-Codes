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

	void addFirst(int data){
		Node newNode = new Node(data);
		if(head==null){
			head = newNode;
		}else{
			Node temp = head;
			newNode.next = head;
			head = newNode;
		}
	}

	//using 3 pointer
	void impRev(){
		Node current = head;
		Node forward = null;
		Node previous = null;

		while(current != null){
			forward = current.next;
			current.next = previous;
			previous = current;
			current = forward;
		}
		head = previous;
	}

	//using recursion
	Node impRevRecur(Node previous, Node current){
		if(current == null)
			return previous;
		Node forward = current.next;
		current.next = previous;

		return impRevRecur(current, forward);
	}

	void rev(){
		head = impRevRecur(null,head);
	}

	void arrayRev(){
		int[] arr = new int[countNode()];
		Node temp = head;
		int i = 0;
		while(temp != null){
			arr[i]=temp.data;
			temp=temp.next;
			i++;
		}

		temp = head;
		i--;

		while(temp != null){
			temp.data = arr[i];
			i--;
			temp = temp.next;
		}

	}

	void stackRev(){
		if(head==null)
			return;

		Stack<Integer> st = new Stack<>();
		Node temp = head;

		while(temp != null){
			st.push(temp.data);
			temp = temp.next;
		}

		temp = head;

		while(temp != null){
			temp.data = st.pop();
			temp = temp.next;
		}
	}



}

class ImplaceRevLinkList{
	public static void main(String[] args){
		LinkedList ll = new LinkedList();
		ll.addFirst(50);
		ll.addFirst(40);
		ll.addFirst(30);
		ll.addFirst(20);
		ll.addFirst(10);

		ll.printLinkedList();

		//ll.impRev();
		//ll.printLinkedList();

		//ll.rev();
		//ll.printLinkedList();
		
		//ll.arrayRev();
		//ll.printLinkedList();

		ll.stackRev();
		ll.printLinkedList();
	}
}



