//Write a program to check if a number is palindrome or not

package kse_package;

public class Palindrome {
	 public static void main(String[] args) { 
//	        int num = 121, rev = 0, temp = num;
//
//	        while (temp != 0) {
//	            int a = temp % 10;
//	         // Get last digit 
//	            rev = rev * 10 + a;
//	         // Append digit (rev becomes 1, then 12, then 121)
//	            temp/= 10;   
//	        }
//	        
//	        if (num == rev)
//	            System.out.println("Palindrome");
//	        else
//	            System.out.println("Not a palindrome");
		 
		 
		 String s="mam";
		 String rev="";
		 
		 for(int i=s.length()-1;i>=0;i--) {
			 rev=rev+s.charAt(i);
		 }
		 
		 if(s.equals(rev)) {
			 System.out.println("plaindorme");
		 }else {
			 System.out.println("not--");
		 }
	    }
}









//num is the original number (121).
//rev will store the reversed number.
//temp is used for the loop so that the original num remains unchanged.



//String str = "madam";
//String rev = new StringBuilder(str).reverse().toString();
//
//if (str.equals(rev))
//    System.out.println("Palindrome");
//else
//    System.out.println("Not a palindrome");
