
import java.io.*;      //imp for InputStreamReader and Buffered Reader
class InputUser{
	public static void main(String[] args) throws IOException{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
        
		System.out.println("Enter num1");
		//int num1 = br.readLine();                    //Error - String Can not be converted to int
                double num1 = Double.parseDouble(br.readLine());

		System.out.println("Enter num2");
		double num2 = Double.parseDouble(br.readLine());

		System.out.println("**************");
		System.out.println(num1/num2);
	}
}
