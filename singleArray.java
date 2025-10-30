package decision;
import java.util.Scanner;
public class singleArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter number of rows: ");
	        int rows = sc.nextInt();

	        System.out.print("Enter number of columns: ");
	        int cols = sc.nextInt();

	        // Declare 2D array
	        int[][] matrix = new int[rows][cols];

	        int sum=0;
	        System.out.println("Enter the elements:");
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                System.out.print("Element ["  +i+  "]["  +j+  "]: ");
	                matrix[i][j] = sc.nextInt();
	                sum=sum+matrix[i][j];
	            }
	            
	        }
	        System.out.println(sum);
	}

}
