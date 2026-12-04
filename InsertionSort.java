
public class InsertionSort {

	private int count;

    public InsertionSort() {
        count = 0;
    }

    public int getCount() {
        return count;
    }
    
    public void sorter(int[] A) {
    	for (int i = 1; i < A.length; i++) {
    		int keyVal = A[i];
    		boolean moreOperations = true;
    		int j = i-1;
    		while (j >= 0 && moreOperations) {
    			count++;
    			if (A[j] > keyVal) {
    				A[j+1] = A[j];
    				j--;
    			} else {
    				moreOperations = false;
    			}
    		}
    		A[j+1] = keyVal;
    	}
    }
	
}


