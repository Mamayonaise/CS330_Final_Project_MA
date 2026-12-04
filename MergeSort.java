
public class MergeSort {

	private int count;
	
	public MergeSort() {
		count = 0;
	}
	
	public int getCount() {
        return count;
    }
	
	public void resetCount() {
		count = 0;
	}
	
	public void split(int A[]) {
		if (A.length > 1) {
			
			//Splitting array in two and setting split arrays
			int midPoint = A.length / 2;
			int[] B = new int[midPoint];
			int[] C = new int[A.length - midPoint];
			
			//filling split arrays
			for (int i = 0; i < midPoint; i++) {
				B[i] = A[i];
			}
			
			for (int i = midPoint; i < A.length; i++) {
				C[i - midPoint] = A[i];
			}
			
			//recursion to keep splitting and then merge
			allTheWay(A, B, C);
		}
		
		
	}
	
	public void merge(int A[], int B[], int C[]) {
			int i = 0;
			int j = 0;
			for (int k = 0; k < A.length; k++) {
				if (i < B.length && j < C.length) {
					count++;
					
					if (B[i] <= C[j]) {
						A[k] = B[i];
						i++;
					}
					else {
						A[k] = C[j];
						j++;
					}
					//if the the arrays aren't both the same length, one will run out before the other:
					//here's a preventative measure for that scenario
				} else if (i < B.length) {
					A[k] = B[i];
					i++;
				}
				else {
					A[k] = C[j];
					j++;
				}	
			}
	}
	
	public void allTheWay(int A[], int B[], int C[]) {
		split(B);
		split(C);
		merge(A, B, C);
	}
	
	
	
	
	
}
