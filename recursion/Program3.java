class Pro3{
	static void printN(int num){
		if(num==11){
			return;
		}
		System.out.println(num);
		printN(++num);
	}
	public static void main(String[] args){
		printN(1);
	}
}
