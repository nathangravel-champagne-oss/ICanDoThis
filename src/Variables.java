import java.util.Scanner;

public class Variables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Read in 1 integer
		//Read in 1 double
		//Read in 1 String
		//Convert the double to an integer, save it in a new variable
		//Switch the two integer values
		//Change the String to uppercase
		//Print out the first three characters of the string, a new line, and then the rest of the string
		  
		
		System.out.println("whats your integer");
		int a = in.nextInt();
		System.out.println("whats your double");
		double b = in.nextDouble();
		in.nextLine();
		System.out.println("whats your string");
		String c = in.nextLine();
		
		
		int d = (int)(b);
		int e = a;
		a=d;
		d=e;
		String output = "";
		for (int x=0;x<c.length();x++){
			char letter = c.charAt(x);
			if (Character.isAlphabetic(letter)) {
				if ((int)(letter)>=97)
			letter -= 32;
				
			}
			output+=letter;
			}
		System.out.println(output);
		c=output;
		output = "";
		for (int x=0;x<3;x++){
			char letter = c.charAt(x);
			output+=letter;
		}
		System.out.println(output);
		output = "";
		for (int x=3;x<c.length();x++){
			char letter = c.charAt(x);
			output+=letter;
		}
		System.out.println(output);
		
		
		
		
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(d);
		in.close();
		
	}

}
