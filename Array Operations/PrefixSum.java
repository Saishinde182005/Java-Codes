import java.util.*;
class PrefixSum {
	static int prefSum(int[] prefArr, int start, int end){
		if(start==0){
			return prefArr[end];
		}else{
			return prefArr[end]-prefArr[start-1];
		}
	}
	public static void main(String[] args){
		int[] arr = new int[]{-3,6,2,4,5,2,8,-9,3,1};
		int[] prefArr = new int[arr.length];
		prefArr[0]=arr[0];

		for(int i=1; i<arr.length; i++){
			prefArr[i]=prefArr[i-1]+arr[i];
		}

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the query start and end index");
		int start = sc.nextInt();
		int end = sc.nextInt();

		System.out.println("Sum of all element from "+start+" to "+end+" is "+prefSum(prefArr,start,end));
	}
}


