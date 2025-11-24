interface LambdaFunctionDemo {
	//void fun();
	
	//int fun(int x);
	
	int fun(int x, int y);
	default void run(){
		System.out.println("In Run");
	}
}

class Client1 {
	public static void main(String[] args){
		//LambdaFunctionDemo obj1 = (n) -> n*n;
		LambdaFunctionDemo obj1 = (x,y) -> x+y;
		System.out.println(obj1.fun(10,20));
 		obj1.run();
	}
}

	
