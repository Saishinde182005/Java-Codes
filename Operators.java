class Operator{
	public static void main(String[] args){

		//Identifiers   (Only use _ , $ Symbols)

		//int 1data = 10;               //Error- not a statement
		//System.out.println(1data);

		//Do not use Keyword as variables
		

		//Operator Types:
		//1) Unary - one operand
		//2) Binary - two operand
		//3) Ternary - Three operand

		//Unary:

	/*	int x = 12;                   
		int result = ++x;                 //13
		System.out.println(result);

		result = x++;                     //13
		System.out.println(result);
		System.out.println(x);            //14

	*/

	/*	int x = 12;
		int result = x++;
		System.out.println(x);            //13
		System.out.println(result);       //12
	*/

	
 	/*	int x = 7;
		int result = x--;
		System.out.println(x);            //6
		System.out.println(result);       //7
	        
		x = 7;
		result = --x;
		System.out.println(x);           //6
		System.out.println(result);      //6
        */

		//Binary
		

       	/*	int x = 7;
		int result = ++x + ++x;
		System.out.println(result);      // 8+9 = 17
		System.out.println(x);           //9
	*/


	/*      int x = 7;
	        int y = 5;
		System.out.println(x+y);	//12
		System.out.println(x-y);        //2
		System.out.println(x*y);        //35
		System.out.println(x/y);        //1
		System.out.println(x%y);        //2
	        
		x += 3;  //x = x+3
	        System.out.println(x);
		x -= 3;  // x = x-3
		System.out.println(x);
	*/


		//Relational

	/*	int x = 8;
		int y = 7;
		System.out.println(x<y);        //false
		System.out.println(x>y);        //true
		System.out.println(x<=y);       //false
		System.out.println(x>=y);       //true
		System.out.println(x==y);       //false
		System.out.println(x!=y);       //true
	        
		//int result = x<y;     //Error- boolean cannot converted to int
	        
		//System.out.println(x&&y);   //Error - bad operand type for binary operator

                //System.out.println(true && y);     //same error
	        
		System.out.println(true && false);   //false
                System.out.println(true || false);   //true
		System.out.println(!true);           //false             

	*/

		//Logical

	/*	int x = 7;
		int y = 8;
		boolean result = (++x < --y) || (x++ < --y);
		System.out.println(result);      //false
		System.out.println(x);           //9
		System.out.println(y);           //6
	*/

		//Bitwise

		int x = 7;
		int y = 8;
		System.out.println(x&y);           //0
		System.out.println(x|y);           //15
		System.out.println(x^y);           //15
		System.out.println(x<<2);          //28

	}
}
