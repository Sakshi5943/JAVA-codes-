package kse_package;

public class patterns {
	
	    public static void main(String[] args) {
	        int n = 5;

	        
	        
	        // 1. Right-angled triangle pattern
	        System.out.println("Right-angled triangle pattern:");
	        for (int i = 1; i <= n; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	        
	        

	        // 2. Inverted triangle pattern
	        System.out.println("\nInverted triangle pattern:");
	        for (int i = n; i >= 1; i--) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }

	        
	        
	        // 3. Number pattern
	        System.out.println("\nNumber pattern:");
	        for (int i = 1; i <= n; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print(j + " ");
	            }
	            System.out.println();
	        }
	       
//	        4. Satr pattern
	        for (int i = 1; i <= 5; i++) {
	            for (int j = 1; j <= i; j++)
	                System.out.print("* ");
	            System.out.println();
	        }
	    }
	}


