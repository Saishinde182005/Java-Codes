class ByteShortCache{
	public static void main(String[] args){
		Short a = 127;
		Short b = 127;

		if(a==b){
			System.out.println("Same");
		}else{
			System.out.println("Not");
		}
	}
}
