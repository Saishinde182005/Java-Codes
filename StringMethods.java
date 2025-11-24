class StringMethods{
	public static void main(String[] args){

		//1) Concat(String)

		String str = new String("Kanha");
		System.out.println(str.concat("Kale"));

		//2) Length
		System.out.println(str.length());

		//3) CharAt(int)
		System.out.println(str.charAt(2));

		//4) CompareTo(String) - return 0 if both same otherwise diff between string
		System.out.println(str.compareTo("Knaha"));     //-13 = a-n

		//5) CompareToIgnoreCase(String)
		System.out.println(str.compareToIgnoreCase("kaNha"));       //0

                //6) indexOf(char)
		System.out.println(str.indexOf('a'));

		//7) replace(char,char)
		System.out.println(str.replace('a','b'));
		System.out.println(str.replace('b','a'));

		//8) substring(int)
		System.out.println(str.substring(2));    //nha

		//9) substring(int,int)
		System.out.println(str.substring(2,4));    //nh

		//10) toLowerCase()
		System.out.println(str.toLowerCase());
		System.out.println(str.toUpperCase());

		//11) trim

		String str1 = new String("     Kanha      ");
		System.out.println("String Before Trim : "+str1);
		System.out.println("String After Trim : "+str1.trim());
	}
}

