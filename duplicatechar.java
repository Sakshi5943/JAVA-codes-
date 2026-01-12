package kse_package;

public class duplicatechar {

	    public static void main(String[] args) {
	        String input = "sakshi";
	        int[] a = new int[125];

	        for (char ch : input.toCharArray()) {
	            a[ch]++;
	        }

	        System.out.println("Duplicate characters:");
	        for (int i = 0; i < a.length; i++) {
	            if (a[i] > 1) {
	                System.out.println((char) i + " appears " + a[i] + " times");
	            }
	        }
	  }
}	    