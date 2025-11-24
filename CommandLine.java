class CommandLine{
	public static void main(String[] args){
		
		int arr[]={10,20,30};
		System.out.println(arr.length);

		System.out.println(args.length);
		
		//System.out.println(args[1]);       //if we dont give runtime argument then exception

		int sum=0;
		for(int i=0; i<args.length; i++){
			//sum=sum+args[i];           //Error - string cannot be converted to int
		        sum=sum+Integer.parseInt(args[i]);
		}
		System.out.println(sum);
	}
}
