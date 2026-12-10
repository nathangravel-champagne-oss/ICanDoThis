import java.util.Scanner;

public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Have the user enter a number, like 22
//		Subtract one from it,  22 – 1 = 21
//		Multiply it with three. (21 x 3 = 63)
//		Add 12 to this number. (63 + 12 = 75)
//		Divide it with three. (75 / 3 = 25)
//		Now add 5 to the above number. (25 + 5 – 30)
//		Subtract the original number from the sum. (30 – 22 = 8)
//		Print out the solution. It should be 8 no matter what they started with!
		Scanner in = new Scanner(System.in);
		System.out.println("enter a number");
		int a = in.nextInt();
		int b=a;
		a-=1;
		a*=3;
		a+=12;
		a/=3;
		a+=5;
		a-=b;
		System.out.println(a);
		
		
		
		
		
		
		
		
		
		
		in.close();
	}

}
