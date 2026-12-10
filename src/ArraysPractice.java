import java.util.Scanner;

public class ArraysPractice {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Give me a size");
		int size1 = in.nextInt();
		double[] dobsize1 = new double[size1];
		
		for (int i=0; i < dobsize1.length; i++) {
			System.out.print("enter a number");
			dobsize1[i] = in.nextDouble();
		}
			double max = dobsize1[0];
			double min = dobsize1[0];
			double sum = 0;
			
		
			for (int u = 0; u < dobsize1.length; u++) {
			if (dobsize1[u] >max) {
				max = dobsize1[u];
			
			}if  (dobsize1[u] < min) {
			min = dobsize1[u];
			}	
			sum += dobsize1[u];
				
			}
			
			
			double mean = sum/dobsize1.length;
			
			
			System.out.println("maxium :"+ max);
			System.out.println("minimum :"+ min);
			System.out.println("median :"+ mean);
			
		
	}
}

	
		
// TODO Auto-generated method stub
//		Ask the user for a size. Create an array of doubles.
//		Loop through and read in values for the elements of the array
//		Print out the max, the min, the average from the array.
//		Sort the array.
//		Print out the elements in sorted order.



