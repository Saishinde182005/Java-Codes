import java.util.*;
class Pro3{

	static void insertsort(int[] arr){
		for(int i=1; i<arr.length; i++){
			int key = arr[i];
			int j=i-1;
			while(j >= 0){
				if(arr[j] > key){
					arr[j+1]=arr[j];
				}else{
					break;
				}
				j--;
			}
			arr[j+1]=key;
		}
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

		insertsort(arr);

		System.out.println("Sorted Array : ");
	        for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}





