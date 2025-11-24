import java.util.*;
class ArrayDemo2D{
	public static void main(String[] args){
		int arr1[][] = new int[2][2];
		arr1[0][0]=10;
		arr1[0][1]=20;
		arr1[1][0]=30;
		arr1[1][1]=40;

		for(int i=0; i<2; i++){
			for(int j=0; j<2; j++){
				System.out.println(arr1[i][j]);
			}
		}

		//Ways to Write 2D Array

		//int arr[][] = new int[][];                 //Error
		//int arr[][] = new int[][3];                //Error
		//int arr[][] = {10,20,30,40};               //Error - int[] cannot converted to int[][]
                //int arr[][] = {{10,20},{30,40}};           //No Error
		//int arr[][] = new int[][3]{{10,20},{30,40}}   //Error
		//int arr[][] = new int[3][3];              //No Error
		//int arr[][] = new int[3][];               //No Error  
		//int arr[][] = new int[][]{{},{},{}}       //No Error
		//int arr[][] = {{10,20},{30,40}};          //No Error
		//int arr[][] = {};                 //No Error

	/*	Scanner sc = new Scanner(System.in);
		System.out.println("Enter the No. of rows in Array :");
		int row = sc.nextInt();

		System.out.println("Enter the No. of columns in Array :");
		int col = sc.nextInt();

		int arr2[][]=new int[row][col];

		System.out.println("Enter the Elements in an array :");
		for(int i=0; i<row; i++){
			for(int j=0; j<col; j++){
				arr2[i][j]=sc.nextInt();
			}
		}

		System.out.println("Elements in an Arrays are :");
		for(int i=0; i<row; i++){
			for(int j=0; j<col; j++){
				System.out.print(arr2[i][j]+" ");
			}
			System.out.println();
		}
	*/

	}
}
