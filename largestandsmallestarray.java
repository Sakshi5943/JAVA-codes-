package kse_package;

public class largestandsmallestarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[]a= {10,15,19,26,39,43,50};
		    int smallest=a[0];
		    int largest=a[0];
		    
		     for(int i=0; i<a.length; i++) {
		    	 if(a[i]<smallest) {
		    	 smallest=a[i];
		    	 }
		    	 if(a[i]>largest) {
		    	 largest=a[i];
		     }
		    }
		     System.out.println("smallest element:"+smallest);
		     System.out.println("largest element:"+largest);
	}

}
