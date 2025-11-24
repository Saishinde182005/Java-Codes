class ClassesObject {

	//Constructor
	ClassesObject(){
		System.out.println("In Constructor");
		System.out.println(this);
	}

	//Parameterised Constructor
	int empId;
	String empName;
	ClassesObject(int empId, String empName){
		this.empId = empId;
		this.empName = empName;
		System.out.println("Emp Id : " +empId+" Emp Name : "+empName);
	}
	

	//Static Block
	static {
		System.out.println("In Static Block");
	}

	//Instance Block
	{
		System.out.println("In Instance Block");
	}

	//Instance and Static Variable
	int x = 10;
	static int y = 20;

	//Instance Method
	void fun(){
		System.out.println("EmpId : "+empId);
		System.out.println("In Fun");
		System.out.println(this);      //Every Instance has this and static doesnt
	}

	//Static method
	static void run(){
		System.out.println("In static Method");
	}

	public static void main(String[] args){
		ClassesObject co = new ClassesObject();
		ClassesObject o1 = new ClassesObject(10,"Sai");
		o1.fun();

		System.out.println(co);
		System.out.println(co.x);    // if print without object then error
		System.out.println(y);

		co.fun();
		run();

		// static int z = 10; //Error- because static var comes before static method
		
	}
}

