import java.util.Random;

public class Generator {
	
	private int n;
	private Random rng;
	
	public Generator(int n) {
		this.n = n;
		this.rng = new Random();
	}
	
	public int[] Generate() {
		 int[] A = new int[n];

	     A[0] = rng.nextInt(n * 4) + 1;
	     
	     for (int i = 1; i < n-1; i++) {
	    	 int newNum = 0;
	    	 boolean duplicate = true;
	    	 
	    	 while (duplicate) {
	    		 newNum = rng.nextInt(n*4) + 1;
	    		 duplicate = false;
	    		 for (int j = 0; j < i; j++) {
	    			 if (A[j] == newNum) {
	                        duplicate = true;
	                    }
	    		 }
	    	 }
	    	 
	    	 A[i] = newNum;
	     }
	     
	     return A;
	     
	}
	

}
