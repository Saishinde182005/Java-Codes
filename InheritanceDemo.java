class InheritanceDemo{
	InheritanceDemo(){
		System.out.println("In Parent Constructor");
	}

	void fun(){
		System.out.println("In Parent fun");	
	}
}

class Child1 extends InheritanceDemo{
	int x =10;
	private int y = 20;
	static int z = 30;
	private static int w = 40;
	Child1(){
		System.out.println("In Child1");
	}
	void fun(){
		super.fun();
		System.out.println("In child1 fun");
	}

	int getter(){
		return y;
	}
}

class Child2 extends Child1{
	int x = 100;
	Child2(){
		super();
		System.out.println("In child2");
		System.out.println("Parent x = "+super.x);
	}
}

class Client{
	public static void main(String[] args){
		Child2 obj = new Child2();
		obj.fun();
		System.out.println("Child x = "+obj.x);
		//System.out.println("y = "+obj.y);         //Error
		System.out.println("y using getter = "+obj.getter());
		System.out.println("z = "+ obj.z);          //if directly print z then error use obj.z    
		//System.out.println("w = "+obj.w);         //Error
	 	InheritanceDemo obj2 = new Child2();

	}
}

