interface InterfaceDemo {
	void Run();
	void fun();

	default void gun(){
		System.out.println("In gun");
	}

	static void mun(){
		System.out.println("In MUn");
	}
}

class ChildInterfaceDemo implements InterfaceDemo{
	public void Run(){
		System.out.println("In Run");
	}
		
	public void fun(){	
		System.out.println("In Fun");
	}
	
	public void gun(){
		System.out.println("In child gun");
	}
	
	public void mun(){
		System.out.println("In childe mun");
	}

	public static void main(String[] args){
		InterfaceDemo obj = new ChildInterfaceDemo();
		obj.Run();
		obj.fun();        
		obj.gun();
		//obj.mun();                          //Error
		InterfaceDemo.mun();

	}
}

