import java.util.*;
class ArrayDemo {
	public static void main(String[] args){
	/*	//int arr[] = {10,"Shashi",20,30,40};          //error - String cannot be converted to int
	        float arr1[] = {10.5f, 20.4f, 30.7f};          // Code Works
                char arr2[] = {'A','B','A','C',65};            //Code Works           //Memory on heap
	        
		int arr3[] = new int[]{10,20,30};                //memory on heap
		System.out.println(arr3[0]);
		System.out.println(arr3[1]);
		System.out.println(arr3[2]);
	        //System.out.println(arr3[3]);                 //Runtime Error
	
	        int arr4[] = new int[3];
		System.out.println(arr4[0]);                //0
		System.out.println(arr4[1]);                //0
		System.out.println(arr4[2]);                //0
               
		arr4[0]=25;
		arr4[1]=25;
		arr4[2]=25;

		for(int i=0; i<arr4.length; i++){
			System.out.println(arr4[i]);
		}


		// Array Input

                Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of an array: ");
                int size = sc.nextInt();

		int arr5[] = new int[size];

		System.out.println("Enter the Elements in an Array: ");
		for(int i=0; i<size; i++){
			arr5[i]=sc.nextInt();
		}

		System.out.println("Elements in an array are : ");
		for(int i=0; i<size; i++){
			System.out.println(arr5[i]);
		}

		//Searching Element in an Arrray

		System.out.println("Enter the Number to be Search: ");
		int num =sc.nextInt();
		boolean isPresent = false;

		for(int i=0; i<size; i++){
			if(arr5[i]==num){
				isPresent=true;
				break;
			}
		}

		if(isPresent = true){
			System.out.println("Number is Present in an Array");
		}else{
			System.out.println("Number is not Present");
		}
        */

		int arr6[] = new int[]{10,20,30,40,50};
		Integer arr7[] = new Integer[]{10,20,30,40,50};

		System.out.println("Array : arr6" + arr6);
		for(int i=0; i<arr6.length; i++){
			System.out.println(arr6[i]);
		}

		System.out.println("Array : arr7"+ arr7);
		for(int i=0; i<arr7.length; i++){
			System.out.println(arr7[i]);
		}
	


	}
}
