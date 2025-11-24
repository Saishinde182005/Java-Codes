import java.util.*;

class Stack{

	int maxSize;
	int[] arr;
	int top;

	Stack(int maxSize){
		this.maxSize = maxSize;

		arr = new int[maxSize];
		top = -1;
	}

	boolean empty(){
		if(top == -1){
			return true;
		}else{
			return false;
		}
	}

	void printStack(){
		if(empty()){
			System.out.println("Stack is empty");
		}else{
			System.out.print("[ ");
			for(int i=top; i>=0; i--){
				System.out.print(arr[i]+" ");
			}
			System.out.println(" ]");
		}
	}

	void push(int data){
		if(top < maxSize-1){
			top++;
			arr[top] = data;
		}else{
			System.out.println("Stack OverFlow");
		}
	}

	void pop(){
		if(empty()){
			System.out.println("Stack is Empty");
		}else{
			System.out.println(arr[top]+" popped");
			arr[top]=0;    //optional
			top--;
		}
	}

	void peek(){
		if(empty()){
			System.out.println("Stack is empty");
		}else{
			System.out.println("Peek Ele : "+arr[top]);
		}
	}

	int size(){
		return top+1;
	}
}	

class ArrayStack {

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of stack ");
		int size = sc.nextInt();

		Stack ll = new Stack(size);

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
