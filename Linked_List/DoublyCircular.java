import java.util.*;
class Node{
	int data;
	Node next = null;
	Node prev = null;
	Node(int data){
		this.data = data;
	}
}

class LinkedListMethod {
	Node head = null;

	void printLinkedList(){
		if(head==null){
			System.out.println("Linked List is Empty");
		}else{
			Node temp = head;
			while(temp.next != head){
				System.out.print(temp.data+"->");
				temp=temp.next;
			}
			System.out.println(temp.data);
		}
	}


	void addFirst(int data){
		Node newNode = new Node(data);
		if(head==null){
			head = newNode;
			newNode.next = newNode;
			newNode.prev = newNode;
		}else{
			newNode.next = head;
			Node temp = head;
			while(temp.next != head){
				temp = temp.next;
			}
			temp.next = newNode;
			newNode.prev = temp;
			head.prev = newNode;
			head = newNode;
		}
	}

	void addLast(int data){
		Node newNode = new Node(data);
		if(head==null){
			head = newNode;
			newNode.next = newNode;
			newNode.prev = newNode;
		}else{
			Node temp = head;
			while(temp.next != head){
				temp = temp.next;
			}
			temp.next = newNode;
			temp.next.prev = temp;
			newNode.next = head;
			head.prev = newNode;
		}
        }

	int countNode(){
		int count = 0;
		if(head==null){
			return 0;
		}

		Node temp = head;
		while(temp.next != head){
			temp = temp.next;
			count++;
		}
		return count+1;
	}

	void addAtPosition(int Pos, int data){
		if(Pos <= 0 || Pos > countNode()+1){
			System.out.println("Invalid Position");
			return;
		}

		if(Pos == 1){
			addFirst(data);
		}else if(Pos == countNode()+1){
			addLast(data);
		}else{
			Node temp = head;
		/*	int i=2;
			while(i < Pos){
				temp = temp.next;
				i++;
			}
		*/

			// Or
		/*	for(int i=1; i<Pos-1; i++){
				temp=temp.next;
			}
		*/

			//OR
			while(Pos-2 != 0){
				temp = temp.next;
				Pos--;
			}

			Node newNode = new Node(data);
			newNode.next = temp.next;
			newNode.prev = temp;
			temp.next.prev = newNode;
			temp.next = newNode;
		}
	}

	void deleteFirst(){
		if(head == null){
			System.out.println("Empty Linked List");
		}else if(head.next == head){
			head = null;
		}else{
			Node temp = head;
			while(temp.next != head){
				temp = temp.next;
			}
			head = head.next;
			temp.next = head;
			head.prev = temp;
		}

	}

	void deleteLast(){
		Node temp = head;
		if(head == null){
			System.out.println("Empty Linked List");
		}else if(temp.next == head){
			head = null;
		}else{
			while(temp.next.next != head){
				temp = temp.next;
			}
			temp.next.prev = null;       // not compulsary
			temp.next=head;
			head.prev = temp;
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
			while(Pos-2 != 0){
				temp = temp.next;
				Pos--;
			}
			temp.next.next.prev = temp;
			temp.next=temp.next.next;
		}
	}

	//Middle using while
	void middleEle(){
		if(head==null){
			System.out.println("Empty Link List");
		}else if(countNode()==1){
			System.out.println("Cannot find Middle of one element");
		}else{
			Node temp = head;
			int len = countNode();
			int count = 0;
			while(count < len/2){
				temp=temp.next;
				count++;
			}
			System.out.println("Middle Element is "+temp.data);
	
		}
	}

	//Middle using 2 pointer(fast and slow pointer);
	void middleEle2ptr(){
		if(head==null){
			System.out.println("Empty Link List");
		}else if(countNode()==1){
			System.out.println("Cannot find Middle of one element");
		}else{
			Node slow = head;
			Node fast = head;

			while(fast.next != head && fast.next.next != head){
				fast = fast.next.next;
				slow = slow.next;
			}
			
			System.out.println("Middle Element is "+slow.data);
	
		}
	}


}

class DoublyCircular {

	public static void main(String[] args){

		LinkedListMethod ll = new LinkedListMethod();

	/*	ll.printLinkedList();
		
		ll.addFirst(20);
		ll.addFirst(10);

		ll.addLast(30);
		ll.addAtPosition(4,40);
		ll.addLast(50);
		ll.addAtPosition(6,60);
		
		ll.printLinkedList();

		ll.addAtPosition(-3,78);

		ll.deleteFirst();
		ll.printLinkedList();

		ll.deleteLast();
		ll.printLinkedList();

		ll.deleteAtPosition(3);
		ll.printLinkedList();

		System.out.println("Total Ele : "+ll.countNode());
                
		ll.middleEle();
		ll.middleEle2ptr();
	*/

				
		Scanner sc = new Scanner(System.in);

		System.out.println("1. PrintLinkedList");
		System.out.println("2. AddFirst");
		System.out.println("3. AddLast");
		System.out.println("4. AddAtPosition");
		System.out.println("5. DeleteFirst");
		System.out.println("6. DeleteLast");
		System.out.println("7. DeleteAtPosition");
		System.out.println("8. CountNode");
		System.out.println("9. MiddleElement");

		char ch;

		do{
			System.out.println("Enter Your Choice");
			int choice = sc.nextInt();

			switch(choice){

				case 1 :
					ll.printLinkedList();
					break;

				case 2 :
					System.out.println("Enter data");
					ll.addFirst(sc.nextInt());
					break;

				case 3:
					System.out.println("Enter data");
					ll.addLast(sc.nextInt());
					break;
				
				case 4:
					System.out.println("Enter data");
					int data = sc.nextInt();
					System.out.println("Enter Position");
					int Pos = sc.nextInt();
					ll.addAtPosition(Pos,data);
					break;

				case 5:
					ll.deleteFirst();
					break;
				
				case 6:
					ll.deleteLast();
					break;

				case 7:
					System.out.println("Enter Position");
					int Pos1 = sc.nextInt();
					ll.deleteAtPosition(Pos1);
					break;
				
				case 8:
					ll.countNode();
					break;

				case 9:
					ll.middleEle();
					break;

				default:
					System.out.println("Enter valid index");
			}

			System.out.println("Do you Want to Continue");
			ch = sc.next().charAt(0);
		}while(ch == 'y' || ch == 'Y');	
	}
}

