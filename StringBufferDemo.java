class StringBufferDemo{
	public static void main(String[] args){

	/*	StringBuffer str1 = new StringBuffer("Shashi");
		System.out.println("str1 : "+str1);
                System.out.println("str1 : "+System.identityHashCode(str1));
		
		//str1 = str1+"Bagal";           //Error - String cannot be converted to stringBuffer
		//System.out.println(str1);
		//System.out.println(System.identityHashCode(str1));
	
		StringBuffer str2 = new StringBuffer("Bagal");
		System.out.println("str2 : "+str2);
                System.out.println("str2 : "+System.identityHashCode(str2));

		//str1=str1+str2;             //Error- Bad operand types on bynary operator
		               		      // "+" cannot use on stringBuffer
	        //str1 = str1.concat(str2);   //Cannot find symbol

		str1=str1.append(str2);
		System.out.println("str1 : "+str1);
		System.out.println("str2 : "+str2);
		System.out.println("str1 : "+System.identityHashCode(str1));
		System.out.println("str2 : "+System.identityHashCode(str2));

		//Str1 has same address after changing the String hence StringBuffer is Mutable

		//String str2 = new StringBuffer("sai"); //error - StrinBuffer Cannot Converted to string

	*/	
		//** Capacity of StringBuffer
		
		StringBuffer sb1 = new StringBuffer();
		StringBuffer sb2 = new StringBuffer("Shashi");
		StringBuffer sb3 = new StringBuffer("Core2Web");
		//System.out.println(sb3.codePointAt(0));                //Find unicode at index
		System.out.println(sb1.capacity());                    //16 - default
	        System.out.println(sb2.capacity());                    //22
	        System.out.println(sb3.capacity());                    //24
								      
		//String str = new String("sai");
		//System.out.println(str.capacity());                    //Error - cannot find Symbol
		

                System.out.println(sb2.capacity());                    //22
		sb2 = sb2.append("Core2Web");
		System.out.println(sb2.capacity());                    //22
	        
		sb2 = sb2.append("Incubators");
		System.out.println(sb2);
		System.out.println(sb2.capacity());                   //46  - capacity = (old capacity +1)*2

	
	}
}
