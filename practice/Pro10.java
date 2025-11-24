import java.util.*;
class Pro10{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of Array : ");
		int m = sc.nextInt();

		System.out.println("Enter the element in array : ");
		int[] arr = new int[m];
		for(int i=0; i<m; i++){
			arr[i]=sc.nextInt();
		}

		int count = 0;
		for(int i=0; i<m; i++){
			for(int j=0; j<m; j++){
				if(i < j && arr[i] > arr[j])
					count++;
			}
		}

		System.out.println("Inversion Count is : "+count);
	}
}





