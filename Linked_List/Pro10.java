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

	int revLinkedList(int len){
		Node temp = head;
		int[] arr = new int[len];
		int j = len-1;
	        while(temp != null){
			arr[j] = temp.data;
			temp = temp.next;
			j--;
		}

		int num = 0;
		for(int i=0; i<len; i++){
			num = num*10+arr[i];
		}
		return num;	
	}
}

class Pro10{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
                
		System.out.println("Enter Number of element in 1st Linked List");
		int num1 = sc.nextInt();

		LinkedList ll1 = new LinkedList();
		System.out.println("Enter Node value in Linked List : ");
		for(int i=1; i<=num1; i++){
			ll1.addLast(sc.nextInt());
		}
	
		System.out.println("Enter Number of element in 2nd Linked List");
		int num2 = sc.nextInt();

		LinkedList ll2 = new LinkedList();
		System.out.println("Enter Node value in Linked List : ");
		for(int i=1; i<=num2; i++){
			ll2.addLast(sc.nextInt());
		}	
		
		int temp1 = ll1.revLinkedList(num1);
		int temp2 = ll2.revLinkedList(num2);

		int temp3 = temp1+temp2;

		LinkedList ll3 = new LinkedList();
		while(temp3 > 0){
			ll3.addLast(temp3%10);
			temp3 /= 10;
		}

		ll3.printLinkedList();

	}
}



