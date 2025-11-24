class InsertionSort {

	static void insertionSortFun(int[] arr){

		//using shifting
		/*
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
		*/

		//Using Swapping
		for(int i=1; i<arr.length; i++){
			for(int j=i-1; j>=0; j--){
				if(arr[j] > arr[j+1]){
					int temp = arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
				}else{
					break;
				}
			}
		}

	}
	public static void main(String[] args){
		int[] arr = new int[]{6,3,4,2,5,1};

		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();

		insertionSortFun(arr);

		System.out.println("After Sorting : ");
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}	
