package kse_package;

public class exceptionhandling {

	public static void main(String[] args) {
		System.out.println("exception started");
		
		        int n = 10;
		        int m = 0;

		        try {
		          
		           
		            int c = n / m;
		            System.out.println(c);
		        }
		        catch (ArithmeticException e) {
		        	
                    // command that prints the exact exception error
		        	e.printStackTrace();
		          
		            // Handling the exception
		            System.out.println(
		                "Error: Division by zero is not allowed!");
		        }
		        finally {
		            System.out.println( "Exception ended.");
		        }
		      }
	}


