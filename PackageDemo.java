import packagedemofolder.*;
class PackageDemo extends Demo{ 
	PackageDemo(){
		System.out.println("Package Demo Constructor");
		System.out.println(x);
		System.out.println(y);
		System.out.println(z);
		System.out.println(w);
	}

	public static void main(String[] args){
		PackageDemo pckdemo = new PackageDemo();
	}

}
