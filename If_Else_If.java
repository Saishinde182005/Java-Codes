class If_Else_If{
	public static void main(String[] args){

	/*	int x = 8;
		int y = 9;
		int z = 17;

		if(x>y && x>z){
			System.out.println(x+" is greater");
		}else if(y>x && y>z){
			System.out.println(y+" is greater");
		}else{
			System.out.println(z+" is greater");
		}
	*/

	/*	int x = 8;         //int x = 118
                int y = 9;         //int y = 19
                int z = 17;        //int z = 17

                if(x>y && x>z){
                        System.out.println(x+" is greater");
                }else if(y>z){
                        System.out.println(y+" is greater");
                }else{
                        System.out.println(z+" is greater");
                }
	*/


	/*	int courseId = 3;
		if(courseId == 1){
			System.out.println("Java Course");
			System.out.println("Includes: Java , DSA , DBMS , OS");
		}else if (courseId == 2){
                        System.out.println("Python Course");
                        System.out.println("Includes: Python , IOT , ML , AI");
		}else if (courseId == 3){
                        System.out.println("BootCamp Course");
                        System.out.println("Includes: C , CPP , DSA");
                }else if (courseId == 4){
                        System.out.println("Flutter Course");
                        System.out.println("Includes: Dart , Flutter");
                }else if (courseId == 5){
                        System.out.println("WebDev Course");
                        System.out.println("Includes: HTML , CSS , JS , React");
                }else if (courseId == 6){
                        System.out.println("Backend Course");
                        System.out.println("Includes: Adv Java , SpringBoot");
                }else{
			System.out.println("Invalid Course Id");
		}
	*/


	/*	int x = 2;          //Not break, hence after two all will print to remove that use break
		switch(x){
			case 1:
				System.out.println("One");
			case 2:
				System.out.println("Two");
			case 3:
				System.out.println("Three");
			case 4:
				System.out.println("Four");
			case 5:
				System.out.println("Five");
			default:
				System.out.println("Invalid Num");
		}
	*/

        /*      int x = 2;          
                switch(x){
                        case 1:
                                System.out.println("One");
				break;
                        case 2:
                                System.out.println("Two");
				break;
                        case 3:
                                System.out.println("Three");
				break;
                        case 4:
                                System.out.println("Four");
				break;
                        case 5:
                                System.out.println("Five");
				break;
                        default:
                                System.out.println("Invalid Num");
                }	
	*/

	/*	char ch = 'B';          
                switch(ch){
                        case 'A':
                                System.out.println("A");
                                break;
                        case 'B':
                                System.out.println("B");              //B
                                break;
                        case 'C':
                                System.out.println("C");
                                break;
                        case 'D':
                                System.out.println("D");
                                break;
                        case 'E':
                                System.out.println("E");
                                break;
                        default:
                                System.out.println("Wrong Input");
                } 
	*/
                

	/*	char ch = 'E';
                switch(ch){
			default:
                                System.out.println("Wrong Input");           //Wrong Input
									     //A
                        case 'A':
                                System.out.println("A");
                                break;
                        case 'B':
                                System.out.println("B");              
                                break;
                        case 'C':
                                System.out.println("C");
                                break;
                        case 'D':
                                System.out.println("D");
                                break;
                     
                }
	*/


	/*      int x = 65;          
                switch(x){
                        case 65:
                                System.out.println("65");       //Error - duplicate case label
                                break;
                        case 'A':
                                System.out.println("A");              
                                break;
                        case 66:
                                System.out.println("66");
                                break;
                        case 'B':
                                System.out.println("B");
                                break;
                        default:
                                System.out.println("No Match Found");
                }
	*/


	/*        double x = 25.5;         //Error 
                switch(x){
                        case 5.5:
                                System.out.println("5.5");
                                break;
                        case 15.5:
                                System.out.println("15.5");              
                                break;
                        case 25.5:
                                System.out.println("25.5");
                                break;
                        case 35.5:
                                System.out.println("35.5");
                                break;
                        case 45.5:
                                System.out.println("45.5");
                                break;
                        default:
                                System.out.println("Wrong Input");
                } 
	*/

	/*	double x = 25.5;         //Output - 25.5 
                switch((int)x){
                        case (int)5.5:
                                System.out.println("5.5");
                                break;
                        case (int)15.5:
                                System.out.println("15.5");
                                break;
                        case (int)25.5:
                                System.out.println("25.5");
                                break;
                        case (int)35.5:
                                System.out.println("35.5");
                                break;
                        case (int)45.5:
                                System.out.println("45.5");
                                break;
                        default:
                                System.out.println("Wrong Input");
                }
	*/

		String cmpName = "Microsoft";    
                switch(cmpName){
			case "Apple":
                                System.out.println("Stev Jobs");
                                break;
                        case "Microsoft":
                                System.out.println("Bill Gates");
                                break;
                        case "Tesla":
                                System.out.println("Elon Musk");
                                break;
                        case "Amazon":
                                System.out.println("Jeff Bezos");
                                break;
                        default:
                                System.out.println("Sai");
                }

	}
}

