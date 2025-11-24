class LinearSearch {
	static int searchEle(int[] arr, int ele){
		for(int i=0; i<arr.length; i++){
			if(arr[i]==ele){
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args){
		int[] arr = new int[]{5,3,7,6,9};
		int ele = 0;

		int index = searchEle(arr,ele);

		if(index==-1){
			System.out.println("Element not found");
		}else{
			System.out.println("Element Found at index : "+index);
		}
	}
}
