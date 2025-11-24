class BinaryRecSearch{

	static int binarySearch(int[] arr,int start, int end, int ele){
		if(start > end){
			return -1;
		}
			
		int mid = (start+end)/2;

		if(arr[mid] == ele)
			return mid;
		if(arr[mid]<ele){
			return binarySearch(arr, start=mid+1, end, ele);
		}else{
			return binarySearch(arr, start, end=mid-1, ele);
		}
	}
	public static void main(String[] args){
		int[] arr = new int[]{1,2,3,4,5,6};
		int index = binarySearch(arr,0,arr.length,4);

		if(index==-1){
			System.out.println("Element Not Found");
		}else{
			System.out.println("Element Found at index : "+index);
		}
	}
}
