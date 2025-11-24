class SelectionSort {

	static void selectionSortFun(int[] arr){
		for(int i=0; i<arr.length-1; i++){
			int min = i;
			for(int j=i+1; j<arr.length; j++){
				if(arr[j] < arr[min]){
					min = j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
		}

	}
	public static void main(String[] args){
		int[] arr = new int[]{6,3,4,2,5,1};

		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();

		selectionSortFun(arr);

		System.out.println("After Sorting : ");
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}	
