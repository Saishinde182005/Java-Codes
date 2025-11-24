import java.util.*;
class Pro4{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of Array : ");
		int m = sc.nextInt();

		System.out.println("Enter the element in array : ");
		int[] arr = new int[m];
		for(int i=0; i<m; i++){
			arr[i]=sc.nextInt();
		}

		for(int i=0; i<m-1; i++){
			int min = i;
			for(int j=i+1; j<m; j++){
				if(arr[j] < arr[min]){
					min=j;
				}
			}
			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
		}

		System.out.println("Sorted Array : ");
	        for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}





