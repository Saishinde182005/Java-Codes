class QuickSort {

	static int partition(int[] arr, int start, int end){
		int pivot = arr[end], pivotIndex = start-1;
		for(int j=start; j<end; j++){
			if(arr[j] < pivot){
				pivotIndex++;
				int temp = arr[j];
				arr[j]=arr[pivotIndex];
				arr[pivotIndex]=temp;
			}
		}
		pivotIndex++;
		int temp=arr[pivotIndex];
		arr[pivotIndex]=arr[end];
		arr[end]=temp;
		return pivotIndex;
	}
	static void quickSortFun(int[] arr, int start, int end){
		if(start >= end){
			return;
		}

		int pivotIndex = partition(arr, start, end);
		quickSortFun(arr, start, pivotIndex-1);
		quickSortFun(arr, pivotIndex+1, end);

	}
	public static void main(String[] args){
		int[] arr = new int[]{6,3,4,2,5,1};
		int[] arr2 = new int[]{1,2,3,4,5,6};

		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();

		quickSortFun(arr, 0, arr.length-1);

		System.out.println("After Sorting : ");
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}	
