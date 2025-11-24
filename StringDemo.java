class StringDemo{
	public static void main(String[] args){
	/*	String str1 = "Kanha";                    //Memory in scp
		String str2 = new String("Kanha");        //Memory on heap
		System.out.println(str1==str2);           //Compares Reference
		System.out.println(str1.equals(str2));    //Compares Content
        */
		String str1 = "Kanha";
		String str2 = "Ashish";
		String str3 = "KanhaAshish";
		
	/*	String str4 = str1+str2;
		System.out.println(str4);          //KanhaAshish
		System.out.println(str3==str4);    //false - (check byteCode) Internally call goes to the append meathod of StringBuilder

                String str5 = str1.concat(str2);   //Here call not goes to any other method
		System.out.println(str5);
		System.out.println(str3==str5);    //false - Check reference

		str5 = str5.intern();
		System.out.println(str3==str5);    // true - Intern method checks if string already preasent on scp if yes then it not make another copy
      */
		System.out.println(str1);
		System.out.println(str2);
		System.out.println(str2+"Bagal");        //Here is also call goes to StringBuilder, But this string not store anywhere hence object created and the garbage collector delete it.
		System.out.println(str1);
		System.out.println(str2);


		// String is Immutable
		System.out.println(System.identityHashCode(str1));
		str1 = str1+"Badhe";                                    //when we make small changes in string the new object is created hence the String is immutable
		System.out.println(System.identityHashCode(str1));
		
            
	}
}
