class RightMax{
	public static void main(String[] args){
		int[] arr = new int[]{-3,6,2,4,5,2,8,-9,1};
		int[] rightMax = new int[arr.length];

		int N = arr.length-1;
		rightMax[N]=arr[N];
		for(int i=N-1; i>=0; i--){
			if(arr[i] > rightMax[i+1])
			       rightMax[i]=arr[i];
			else
				rightMax[i]=rightMax[i+1];
		}

		System.out.println("RightMax Element is ");
		for(int x : rightMax){
			System.out.print(x+" ");
		}
		System.out.println();	
	}
}
