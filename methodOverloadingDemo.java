class methodOverloadingDemo{
	
	void fun(float x, double y){
		System.out.println("Int, Float");
	}

	void fun(float x, int y){
		System.out.println("Float, Int");
	}
	
	void fun(int x){
		System.out.println("Int");
	}

	void fun(float y){
		System.out.println("Float");
	}

	void fun(Integer x){
		System.out.println("Integer");
	}

	void fun(String x){
		System.out.println("String");
	}

	void fun(StringBuffer y){
		System.out.println("String Buffer");
	}

	void fun(Object o){
		System.out.println("Object");
	}

	void fun(int ... x){
		System.out.println("var No. of arguments");
	}

	public static void main(String[] args){
		methodOverloadingDemo obj = new methodOverloadingDemo();
		obj.fun(10,20.5f);
		obj.fun(10);
		//obj.fun(10.5);     //Error - No match or Not upgraded to anything
		obj.fun(10.4f);
		obj.fun('A');
		obj.fun(10l);
		obj.fun();

		obj.fun("Sai");
		obj.fun(new String("Sai"));
		obj.fun(new StringBuffer("Sai"));
		//obj.fun(null);             //Error - Ambeuguity between String and StringBuffer
	}

}
