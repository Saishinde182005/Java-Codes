import java.util.*;
class Pro8{

	static int partition(int[] arr, int start, int end){
		int pivot = arr[end], pivotIndex = start-1;
		for(int i=start; i<end; i++){
			if(arr[i] < pivot){
				pivotIndex++;
				int temp = arr[i];
				arr[i]=arr[pivotIndex];
				arr[pivotIndex]=temp;
			}
		}
		pivotIndex++;
		int temp = arr[pivotIndex];
		arr[pivotIndex]=arr[end];;
		arr[end] = temp;
		return pivotIndex;
	}

	static void quickSort(int[] arr, int start, int end){
		if(start >= end){
			return;
		}

		int pivotIndex = partition(arr, start, end);
		quickSort(arr, start, pivotIndex-1);
		quickSort(arr, pivotIndex+1, end);
	}

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of Array : ");
		int m = sc.nextInt();

		System.out.println("Enter the element in array : ");
		int[] arr = new int[m];
		for(int i=0; i<m; i++){
			arr[i]=sc.nextInt();
		}

		quickSort(arr,0,arr.length-1);

		System.out.println("Sorted Array : ");
	        for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}





