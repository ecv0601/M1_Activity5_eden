/**
 * 
 */
package WhatsYourName;

/**
 * 
 */
import java.util.Scanner;
public class computesumdiffproduct {

	/**
	 * @param args
	 */
	
	
	// Method to get the sum of two integers
    public static int sumTwoNumbers(int num1, int num2) {
        return num1 + num2;
    }
    
	// Method to get the diff of two integers
    public static int diffTwoNumbers(int num1, int num2) {
        return num1 - num2;
    }
    
    // Method to get the product of two integers
    public static int prodTwoNumbers(int num1, int num2) {
        return num1 * num2;
    }
	
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Scanner scanner = new Scanner(System.in);		
		System.out.println("Enter first integer:");		
		int firstNum = scanner.nextInt();
		System.out.println("Enter second integer:");		
		int seconNum = scanner.nextInt();
		
		//int sum = firstNum + seconNum;
		//int difference =  seconNum - firstNum;
		//int product =  firstNum * seconNum;
		
		int sumResult = sumTwoNumbers(firstNum, seconNum);
		int diffResult = diffTwoNumbers(firstNum, seconNum);
		int prodResult = prodTwoNumbers(firstNum, seconNum);
				
		System.out.println("Sum: " + sumResult);
		System.out.println("Difference: " + diffResult);
		System.out.println("Product: " + prodResult);
		
		scanner.close();
                
	}

}
