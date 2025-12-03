/**
 * 
 */
package WhatsYourName;

/**
 * 
 */
import java.util.Scanner;
public class whatsyourage {

	/**
	 * @param args
	 */
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Scanner scanner = new Scanner(System.in);		
		System.out.println("Enter your age:");		
		int age = scanner.nextInt();
		System.out.println("Your age as int: " + age);
		//int age = 18;
		double ageDouble =  age;
		System.out.println("Your age as double: " +  ageDouble);
		scanner.close();
                
	}

}
