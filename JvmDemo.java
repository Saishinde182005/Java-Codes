import java.util.*;
class JvmDemo {
	static int x = 10;

	public static void main(String[] args){
		
	
	/*	System.out.println("Start Code");

		if(x==10){
			System.out.println("IF Code");
		}else{
			System.out.println("Else Code");
		}

		System.out.println("End Code");
	*/



		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		System.out.println(x);
		sc.close();
		String name = sc.next();          //Exception occurs at runtime because after scanner closing we cannot take the input 
		System.out.println(name);
	}
}

