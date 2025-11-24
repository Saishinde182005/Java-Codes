class BubbleSort {

	static int count = 0;
	static void bubbleSortFun(int[] arr){
		for(int i=0; i<arr.length-1; i++){
			boolean swap = false;
			for(int j=0; j<arr.length-1-i; j++){
				if(arr[j] > arr[j+1]){
					int temp = arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
					swap=true;
				}
				count++;
			}

			if(swap==false){
				break;
			}
		}

	}
	public static void main(String[] args){
		int[] arr = new int[]{6,3,4,2,5,1};
		int[] arr2 = new int[]{1,2,3,4,5,6};

		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();

		bubbleSortFun(arr);

		System.out.println("After Sorting : ");
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();

		System.out.println(count);
	}
}	
