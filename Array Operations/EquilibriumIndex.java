class EquilibriumIndex{
	static int fun(int[] arr){
		for(int i=0; i<arr.length; i++){
			int leftSum=0, rightSum=0;
			for(int j=0; j<i; j++){
				leftSum += arr[j];
			}

			for(int j=i+1; j<arr.length; j++){
				rightSum += arr[j];
			}

			if(leftSum == rightSum){
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args){
		int[] arr = new int[]{-7,1,5,2,-4,3,0};

		System.out.println("First Equilibrium Index is : "+fun(arr));
	}
}


