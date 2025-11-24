import java.util.*;
class CarryForward {
	public static void main(String[] args){
		int[] arr = new int[]{3,4,5,1,2,7,9,8};

		int[] leftMax = new int[arr.length];
		leftMax[0]=arr[0];

		for(int i=1; i<arr.length; i++){
			if(arr[i] > leftMax[i-1])
				leftMax[i]=arr[i];
			else
				leftMax[i]=leftMax[i-1];
		}

		System.out.println("Enter index upto 7");
		Scanner sc = new Scanner(System.in);
		int index = sc.nextInt();

		System.out.println("Maximum value is "+leftMax[index]);
	}
}
