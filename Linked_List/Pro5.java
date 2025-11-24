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

	boolean checkLinkList(){

		if(head == null || head.next == null)
			return true;

		Node temp = head;
		while(temp.next != null){
		       if(temp.data >= temp.next.data){
			       return false;
		       }
		       temp = temp.next;
		}
		return true;
	}
}

class Pro5{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
                
		System.out.println("Enter Number of element in Linked List");
		int num = sc.nextInt();

		LinkedList ll = new LinkedList();
		System.out.println("Enter Node value in Linked List : ");
		for(int i=1; i<=num; i++){
			ll.addLast(sc.nextInt());
		}

		if(ll.checkLinkList() == true){
			System.out.println("Linked List is Strictly increasing");
		}else{
			System.out.println("Linked List is not in increasing manner");
		}

	}
}



