package classdemos;

public class LoopDemo {

	public static void main(String[] args) {
		
		// initialize a counter variable before the loop
		int count = 1; //Starting point (initialization)
		
		//the while loop: Runs as long as count is less than or equal to 5 (continuation condition)
		while(count <= 5) {
			//print the current count
			System.out.println(count);
			
			//update the counter to avoid infinite loop
			count = count + 1; // or count += 1;
		}
		
		//after the while loop ends, print a completion message
		System.out.println("While loop has completed."); //Runs once the condition is false
		
		//the for loop: Initializes, checks conditions, and updates in one line
		for(int i = 1; i <= 10; i++) { // i starts at 1, runs while i <= 10
			//print the current value of i
			System.out.println(i); // Displays the value of each iteration
		}
		
		//after the for loop ends, print a completion message
		System.out.println("For loop has completed.");
		
		//nested loops: 
		//outer loop
		for(int i = 0; i <= 3; i++) { //Runs 3 times (rows)
			
			for(int j = 0; j <= 3; j++) { //Runs 3 times for each i (columns)
				
			//Print the product of i & j
			System.out.print("Product of " + i + " + " + j + " = " + (i * j) + " "); //
				
			}
			//new line after each row
			System.out.println(); //moves to next line
		}
		
		System.out.println("Nested loops have completed");

	}

}
