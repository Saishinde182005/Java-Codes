class DataTypes{
	public static void main(String[] args){
		//byte x = 10;      //10
		//byte x = 127;     //127  
		//byte x = -128;    //-128
		//byte x = 128;       //Error-Possible lossy conversion from int to byte
		//byte x = (byte) 128;  //Typecast = -32768
		byte x = (byte)255;    //-1

		//short y = 32767;   // 32767
		//short y = 32768;   //Error - possible lossy conversion from int to short
		//short y = (short) 32768;  //Typecast = -32768
		//short y = (short) 32770;    //Typecast = -32766
		short y = (short) 65535;     //-1


		//int z ;                // Error - z might not have been initialized(Initialization is mandatory in java )
		//int z = 2140000000;     //2140000000
	        //int z = 2150000000;       //Error - integer number to large
		//int z = 2147483648;       //Error - integer number to large
		//int z = (int) 2147483648;   //int is Threshold datatypes hence
					    //Error - integer number to large;

		//int z = 2147483648L;        //Error- possible lossy conversion from long to int


		//long z = 2147483648l;        // l or L both runs
		//long z = 2147483648;         //Error - Integer No. too large

		//int z = 25.5f;              //Error - float cannot convert to int 
		int z = (int)25.5f;          //25

		System.out.println(x);
		System.out.println(y);
		System.out.println(z);



		//Binary Demo

		//byte a = 0b00001010;            //10
		//int a = (byte)0b10101111;       //175
		byte a = (byte)0b11110100;        //-12
		System.out.println(a);         
		


		float b = 48.55f;               //48.55
		//float b = 48.55;              //Error - possible lossy conversion from double to float
		
		System.out.println(b);    

		//char c = 'A';               //A
		//char c = 'z';               //z
		//char c = '8';                 //8
		char c = 67;                  // C
		System.out.println(c);	

		String str = "\u0906 \u0908";
		System.out.println(str);

		boolean d = true;         //true
		//boolean d = 1;        //Error - int cannot be converted to boolean
		System.out.println(d);
	}
}
