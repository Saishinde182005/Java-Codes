import java.util.*;
class Pro5{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of Array : ");
		int m = sc.nextInt();

		System.out.println("Enter the color in array : ");
		int[] arr = new int[m];
		for(int i=0; i<m; i++){
			arr[i]=sc.nextInt();
		}

		for(int i=0; i<m; i++){
			boolean swap = false;
			for(int j=0; j<m-i-1; j++){
				if(arr[j] > arr[j+1]){
					int temp = arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
					swap=true;
				}
			}

			if(swap == false){
				break;
			}
		}

		System.out.println("Sorted Array Color: ");
	        for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}





