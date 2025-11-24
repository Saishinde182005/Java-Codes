import java.io.*;
class WrapperIO {
	public static void main(String[] args)throws IOException{

		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);

		System.out.println("Enter Society Name");
		String socName = br.readLine();

		System.out.println("Enter Wing Name");
		//char wName = br.readLine().charAt(0);
                char wName = (char)br.read(); 
		br.readLine();

		System.out.println("Enter Flat Number");
		int flatNo = Integer.parseInt(br.readLine());

		System.out.println("Enter Flat Rent");
		float rent = Float.parseFloat(br.readLine());

		System.out.println("Society Name : "+socName);
		System.out.println("Wing Name : "+wName);
		System.out.println("Flat Number : "+flatNo);
		System.out.println("Rent : "+rent);
	}
}



