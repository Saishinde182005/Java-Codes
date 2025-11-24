import java.util.*;

class Stack{

	int maxSize;
	char[] arr;
	int top;

	Stack(int maxSize){
		this.maxSize = maxSize;

		arr = new char[maxSize];
		top = -1;
	}

	boolean empty(){
		if(top == -1){
			return true;
		}else{
			return false;
		}
	}

	void push(char data){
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
			arr[top]=0;    //optional
			top--;
		}
	}

	char peek(){
		if(empty()){
			return ' ';
		}else{
			return arr[top];
		}
	}

	int size(){
		return top+1;
	}
} 	

class Parenthesis {

	static boolean checkParenthesis(String str){

		Stack st = new Stack(str.length());

		for(int i=0; i<str.length(); i++){
			char ch = str.charAt(i);

			if(ch == '(' || ch == '{' || ch == '['){
				st.push(ch);
			}

			if(ch == ')'  || ch == '}'  || ch == ']'){
				if(st.empty()){
					return false;
				}

				char top = st.peek();
				if((ch == ')' && top == '(') || (ch == '}' && top == '{') || (ch == ']' && top == '[')){
				       st.pop();
			        }else{
			 		return false;
				}		
			}

		}

		return st.empty();
	}

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String of Paranthesis ");
		String str = sc.next();	
		
		boolean isBalance = checkParenthesis(str);	

		if(isBalance){
			System.out.println("Balance String");
		}else{
			System.out.println("String is not Balance ");
		}
	}

}
