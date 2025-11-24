class Pro2{
	static int printNum(int num){
		if(num==0)
			return 1;
		return 5+printNum(--num);
	}	
	public static void main(String[] args){
		System.out.println("Output : "+printNum(3));
	}
}
