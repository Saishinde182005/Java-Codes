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

	int sumOfNode(){
		Node temp = head;
		int sum = 0;
		while(temp != null){
		       sum += temp.data;
		       temp = temp.next;
		}
		return sum;
	}
}

class Pro1{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. of Elements in Linked List");
		int num = sc.nextInt();
                
		LinkedList ll = new LinkedList();
		System.out.println("Enter Node value in Linked List : ");
		for(int i=1; i<=num; i++){
			ll.addLast(sc.nextInt());
		}

		System.out.println("Sum of All Node is : "+ll.sumOfNode());

	}
}



