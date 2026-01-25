//write a program to find the second largest element from array

package kse_package;

import java.util.Arrays;

import java.util.Scanner;

public class Secondlargest_array {

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter size of array: ");
		        int n = sc.nextInt();
		        int[] a = new int[n];

		        System.out.println("Enter " + n + " elements:");
		        for (int i = 0; i < n; i++) {
		            a[i] = sc.nextInt();
		        }
		        for (int i = 1; i < n; i++) 	           
		        for (int j = 0; j < n; j++)      
		        if (a[i]>a[j]) {
		            max=a[i];
		            a[i]=a[j];
		            a[j]=max;
		    }
		        System.out.println("second largest"+a[a.length-2]);
		}
		    
		   
	}



		// TODO Auto-generated method stub
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println("Enter size array;");
//		
//		int A= sc.nextInt();
//		int[] a = new int[A];
//		
//	
//		
//		System.out.println("Enter"+ A +"elements:");
//		
//        for(int i = 0; i < A; i++) {
//            a[i] = sc.nextInt();
//        }
//        
//		Arrays.sort(a);

//        System.out.println("Second largest: " + a[a.length-2]);
//
//	}

}


//without using sort method

//class Secondlargest_array {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        // Input array size
//        System.out.print("Enter the size of the array: ");
//        int n = sc.nextInt();
//
//        int[] arr = new int[n];
//
//        // Input array elements
//        System.out.println("Enter " + n + " elements:");
//        for(int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//
//        // Initialize largest and second largest
//        int largest = Integer.MIN_VALUE;
//        int secondLargest = Integer.MIN_VALUE;
//
//        for(int i = 0; i < n; i++) {
//            if(arr[i] > largest) {
//                secondLargest = largest;
//                largest = arr[i];
//            } else if(arr[i] > secondLargest && arr[i] != largest) {
//                secondLargest = arr[i];
//            }
//        }
//
//        // Output
//        if (secondLargest == Integer.MIN_VALUE) {
//            System.out.println("There is no second largest element.");
//        } else {
//            System.out.println("Second largest element is: " + secondLargest);
//        }
//    }
//}

public class Secondlargest_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array;");
		
		int a= sc.nextInt;
		int[] arr = new int[a];
		
		Arrays.sort(arr);

        System.out.println("Second largest: " + a[a.length-1]);

	}

}
