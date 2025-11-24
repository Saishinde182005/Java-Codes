class If_Else_Statement{
	public static void main(String args[]){
		
		//If Statements
	
	/*	int x = 5;
		System.out.println("Statement 1");               //Statement 1

		if(x<10){                                        //true
			System.out.println("Statement 2");       //Statement 2
		}

		System.out.println("Statement 3");               //Statement 3

	*/

	/*
		int x = 15; 
		System.out.println("Statement 1");               //Statement 1
		if(x>10){                                        //false
			System.out.println("Statement 2");       //Statement 2
		}
		System.out.println("Statement 3");               //Statement 3
	*/

	/*	boolean x = true;
		System.out.println("Statement 1");              //Statement 1
		if(x){                                          //True
			System.out.println("Statement 2");      //Statement 2
		}
		System.out.println("Statement 3");              //Statement 3
	*/

	/*	int x = 10;
		int y = 9;
		System.out.println("Statement 1");
		if(--x <= ++y){
			System.out.println("Statement 2");         //true
		}
		System.out.println("Statement 3");
	*/

	/*	int x = 10;
                int y = 9;
                System.out.println("Statement 1");
                if(x = y){                                 //Error - int cannot be converted to boolean

                        System.out.println("Statement 2");         
                }
                System.out.println("Statement 3");
	*/

	/*	int x = 10;
                int y = 11;
                System.out.println("Start Code");

                if(x==y){
                        System.out.println("In If");         
                }else{
			System.out.println("In Else");
		}
                System.out.println("End Code");
        */

	/*	boolean x = false;
		boolean y = true;
		System.out.println("Start Code");             //Start Code
		if(x = y){
			System.out.println("In If");          //In If
		}else{
			System.out.println("In Else");
		}
		System.out.println("End Code");               //End Code
	*/

		//Ternary 

	/*	int x = 7;
		int y = 8;
		System.out.println((x>y) ? (x + "is greater") : (y+ "is greater"));
	*/

		int x = 18;
		int y = 9;
		int z = 7;
		if(x>y && x>z){
		       System.out.println(x+ " is greater");
	        }	       
	}
}
