import java.util.Arrays;
import java.util.Scanner;

public class ArraysPractice {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		// TODO Auto-generated method stub
//		Ask the user for a size. Create an array of doubles.
//		Loop through and read in values for the elements of the array
//		Print out the max, the min, the average from the array.
//		Sort the array.
//		Print out the elements in sorted order.
		System.out.println("what do you want the size of the array to be");
		int s =in.nextInt();
		System.out.println("now enter the elements of your array");
		double[] array =new double[s];
		int p = 0;
		for (int i=0;i<s; i++) {
			array[p]=in.nextDouble();
			p++;
			
			
		}
		System.out.println();
		System.out.println("your array is");
		p=0;
		double max = 0;
		double min = array[0];
		for (int i=0;i<s; i++) {
			if (array[p]>max ) {
				max=array[p];
			}
			if (array[p]<min ) {
				min=array[p];
			}
			System.out.println(array[p]);
			p++;
			
		}		
		System.out.println();
		System.out.println("the min value is");
		System.out.println(min);
		System.out.println("the max vaule is");
		System.out.println(max);
		System.out.println();
		System.out.println("the array sorted is");
		
		Arrays.sort(array);
		p=0;
		for (int i=0;i<s; i++) {
			System.out.println(array[p]);
			p++;
			
		}		
		in.close();
	}

}
