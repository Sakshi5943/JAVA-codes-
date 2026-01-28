//Write a program to get previous and next palindrome number


package kse_package;

import java.util.Scanner;


public class previousandnext_palindrome {
	
	 
    public void next(int num) {
        num++;
        while (true) {
            int temp = num;
            int rev = 0;
            while (temp > 0) {
                int digit = temp % 10;
                rev = rev * 10 + digit;
                temp = temp / 10;
            }
            if (rev == num) {
                System.out.println("Next palindrome: " + num);
                break;
            }
            num++;
        }
    }

    
    public void previous(int num) {
        num--;
        while (num >= 0) {
            int temp = num;
            int rev = 0;
            while (temp > 0) {
                int digit = temp % 10;
                rev = rev * 10 + digit;
                temp = temp / 10;
            }
            if (rev == num) {
                System.out.println("Previous palindrome: " + num);
                break;
            }
            num--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check: ");
        int num = sc.nextInt();

        previousandnext_palindrome obj = new previousandnext_palindrome();
        obj.previous(num);
        obj.next(num);
    }
}



