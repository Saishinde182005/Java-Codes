class IntegerCache {
	public static void main(String[] args){

	/*	int x = 10;
		//int y = (int)2147483648;
		
		int y = (int)2147483648l;

		System.out.println(x);               //10
		System.out.println(y);               //Error - Integer value to large
	*/


	/*	int x = 10;
		int y = 10;
                System.out.println((x==y) ? ("Equals") : ("Not Equals"));       //Equal - Store in stack
		

		Integer a = 127;
		Integer b = 127;
		System.out.println(System.identityHashCode(a));
		System.out.println(System.identityHashCode(b));
		System.out.println((a==b) ? ("Equals") : ("Not Equals"));       //Equal - stored in Integer Cache

		Integer c = 128;
		Integer d = 128;
		System.out.println(System.identityHashCode(c));
		System.out.println(System.identityHashCode(d));
		System.out.println((c==d) ? ("Equals") : ("Not Equals"));       //not Equal - store on heap

		int e = 128;
		int f = 128;
		System.out.println((e==f) ? ("Equals") : ("Not Equals"));       // Equal - stack

	        
		// In case of "int" the value is compared but in case of "Integer" the reference is compared
	
	*/

		Integer x = 225;
		Integer y = 225;                         //here Integer is downgraded to int
		if(x==y){
			System.out.println("Equals");
		}else{
			System.out.println("Not Equals");
		}

		System.out.println(System.identityHashCode(x));
		System.out.println(System.identityHashCode(y));
	}
}
