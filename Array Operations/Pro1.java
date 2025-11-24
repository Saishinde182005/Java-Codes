class Pro1{
	public static void main(String[] args){
		char[] arr = new char[]{'a','b','e','g','a','g'};
		int Acount = 0, pairCount = 0;
		for(int i=0; i<arr.length; i++){
			if(arr[i]=='a')
				Acount++;
			else if(arr[i]=='g')
				pairCount = pairCount+Acount;
		}

		System.out.println("Pairs are "+pairCount);
	}
}
