class ParentOverridingDemo {
	/*void fun(){
		System.out.println("In Fun");
	}

	Object gun(){
		System.out.println("Parent Object gun");
		return new Object();
	}
	
	Object mun(){
		System.out.println("Parent Object mun");
		return new Object();
	}*/

	//Private, Static, Final cannot override
	
	//private void fun(){                   //Error - Private method cannot override
	//final void fun(){                     //Error
	void fun(){
		System.out.println("In Parent void fun");
	}
}

class ChildOverridingDemo extends ParentOverridingDemo {
	/*void fun(){
		System.out.println("In Child Fun");
	}

	void run(){
		System.out.println("In Child Run");
	}

	Object gun(){
		System.out.println("Child Object gun");
		return new Object();
	}

	String mun(){
		System.out.println("Child String mun");
		return "Sai";
	}*/

	void fun(){
		System.out.println("In Child Fun");
	}
}

class OverridingDemo {
	public static void main(String[] args){
		ParentOverridingDemo obj = new ChildOverridingDemo();
		/*obj.fun();
		//obj.run();         //Error- cannot find in parent
		obj.gun();
		obj.mun(); */

		obj.fun();
	}
}
