class MergeSort {

	static void mergeFun(int[] arr, int start, int mid, int end){
		int n1=mid-start+1;
		int n2=end-mid;

		int[] leftArr = new int[n1];
		int[] rightArr = new int[n2];

		for(int i=0; i<n1; i++){
			leftArr[i]=arr[start+i];
		}
		for(int i=0; i<n2; i++){
			rightArr[i]=arr[mid+1+i];
		}

		int i=0, j=0, k=start;

		while(i<n1 && j<n2){
			if(leftArr[i] < rightArr[j]){
				arr[k]=leftArr[i];
				i++;
			}else{
				arr[k]=rightArr[j];
				j++;
			}
			k++;
		}


		while(i<n1){
			arr[k]=leftArr[i];
			i++;
			k++;
		}

		while(j<n2){
			arr[k]=rightArr[j];
			j++;
			k++;
		}
	}

	static void divideFun(int[] arr,int start, int end){
		if(start >= end){
			return;
		}

		int mid =(start+end)/2;
		divideFun(arr,start,mid);
		divideFun(arr,mid+1,end);
		mergeFun(arr,start,mid,end);
	}
	public static void main(String[] args){
		int[] arr = new int[]{6,3,4,2,5,1};
		int[] arr2 = new int[]{1,2,3,4,5,6};

		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();

		divideFun(arr,0,arr.length-1);

		System.out.println("After Sorting : ");
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}	
