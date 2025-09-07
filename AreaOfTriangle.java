package JavaAreaOfTriangle; // project created in eclipse
import java.util.Scanner; // import scanner class

public class AreaOfTriangle { // public class 'AreaOfTriangle' made

	public static void main(String[] args) {// reads,runs and executes code
	System.out.println("Code created for calculating Area of Triangle");// display text
	
	double base, height, area; // declared variables
	
	Scanner input = new Scanner(System.in); // opened scanner (System.in) allows keyboard use
	
	System.out.print("Put down value of the base: "); // display text
	base = input.nextDouble(); // reads in the value put down from user to scanner, the value
	// stored in variable base
	
	System.out.print("Put down value of height: "); // display text
	height = input.nextDouble(); // reads in the value put down from user to scanner, the value
	// stored in variable height
	
	input.close(); // closes the scanner
	
	System.out.println("Base: " + base + " , " + " Height: " + height); // display the values user
	// put down for base and height
	
	area = base/2 * height; // equation to calculate the area of triangle
	
	System.out.println("Area of triangle = " + area); // display area of triangle
	
	}

}

//Result:
//Put down value of height: 50
//Base: 100.0 ,  Height: 50.0
//Area of triangle = 2500.0
