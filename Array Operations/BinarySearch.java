class BinarySearch{

	static int binarySearch(int[] arr, int ele){
		int start =0, end=arr.length-1;
		while(start <= end){
			int mid = (start+end)/2;

			if(arr[mid] == ele)
				return mid;
			if(arr[mid]<ele){
				start=mid+1;
			}else{
				end=mid-1;
			}
		}
		return -1;
	}
	public static void main(String[] args){
		int[] arr = new int[]{1,2,3,4,5,6};
		int index = binarySearch(arr,4);

		if(index==-1){
			System.out.println("Element Not Found");
		}else{
			System.out.println("Element Found at index : "+index);
		}
	}
}
