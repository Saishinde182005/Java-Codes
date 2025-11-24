/*class IODemo{
	public static void main(String[] args){
		System.out.println("Hello World");

	//	char ch = System.in.read();                  //Error  - Possible lossy conversiom from int to char
		
		int ch = System.in.read();                   //IOExceptio occurs
		System.out.println(ch);
	}
}
*/


/*
import java.io.*;
class IODemo{
	public static void main(String[] args) throws IOException {
		System.out.println("Hello World");

		int ch = System.in.read();
		System.out.println(ch);
	}
}
*/


/*
import java.util.Scanner;
//import java.util.*;

class IODemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number 1");
		int num1 = sc.nextInt();
		
		System.out.println("Enter number 2");
		int num2 = sc.nextInt();

		System.out.println(num1+num2);
	}
}
*/


import java.util.*;
class IODemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Employee Name:");
		String empName = sc.nextLine();                           //next - only read upto space otherwise use nextLine 

		System.out.println("Enter Employee ID: ");
		int empId = sc.nextInt();

		System.out.println("Enter Employee Salary : ");
		float empSal = sc.nextFloat();
	
		sc.nextLine();                 //Use this because nextFloat or nextInt do not take the "\n" and that is taken by nextLine hence use this line to remove buffer

		System.out.println("Enter Employee Company : ");
		String empCom = sc.nextLine();

		sc.close();        //Not compulsary but best practice to use because it free up the space

		System.out.println("Employee Name : "+empName);
		System.out.println("Employee Id : "+empId);
		System.out.println("Employee Salary : "+empSal);
		System.out.println("Employee Company : "+empCom);
	
	}
}

