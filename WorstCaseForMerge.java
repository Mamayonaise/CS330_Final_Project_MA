
public class WorstCaseForMerge {

	public void setUp(int A[]) { //
		
		if (A.length > 1) {
			int midPoint = A.length / 2;
			int[] B = new int[midPoint];
			int[] C = new int[A.length - midPoint];
			
			int j = 0;
			int k = 0;
			
			//filling split arrays
			for (int i = 0; i < A.length; i++) {
				if (i % 2 == A.length % 2) {
					B[j] = A[i];
					j++;
				}
				else {
					C[k] = A[i];
					k++;
				}
			}
			
			//Recursive portion
			setUp(B);
			setUp(C);
			
			for (int i = 0; i<midPoint; i++) {
				A[i] = B[i];
			}
			for (int i = midPoint; i < A.length; i++) {
				A[i] = C[i - midPoint];
			}
		}
		
	}
	
}
