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

	boolean searchNode(int num){
		Node temp = head;
		boolean isPresent = false;
		while(temp != null){
		       if(temp.data == num){
			       isPresent = true;
			       break;
		       }
		       temp = temp.next;
		}
		return isPresent;
	}
}

class Pro2{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
                
		System.out.println("Enter Number of element in Linked List");
		int num = sc.nextInt();

		LinkedList ll = new LinkedList();
		System.out.println("Enter Node value in Linked List : ");
		for(int i=1; i<=num; i++){
			ll.addLast(sc.nextInt());
		}
		
		System.out.println("Enter Number to check from Linked List");
		int node = sc.nextInt();

		if(ll.searchNode(node) == true){
			System.out.println("Element is Present");
		}else{
			System.out.println("Element is not Present");
		}

	}
}



