// Write a Java program that creates a thread using Runnable and
//prints numbers from 1 to 10 with a delay.

package kse_package;


class Multithreading implements Runnable {
	    public void run() {
	        for (int i = 1; i <= 10; i++) {
	            System.out.println("Number: " + i);
	            
	            try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				} 
	            
	        }
	    }

	    public static void main(String[] args) {
	    	Multithreading np = new Multithreading();
	        Thread t = new Thread(np);
	        t.start();  // Start the thread
	    }
	}



