public class Main {

	public static void main(String[] args) {
/*		Generator gen = new Generator(25);
	    int[] data = gen.Generate();

	    for (int i = 0; i < data.length; i++) {
	        System.out.print(i+1 + ": " + data[i] + "\n");
	    }
	    System.out.println();
*/
	
	    int[] sizes = {300, 1000, 3500, 9000};
	    int runs = 20;
	    
	    for (int k = 0; k < sizes.length; k++) {
	    	int n = sizes[k];
	    	Generator newGen = new Generator(n);
	    	
	    	/*Insertion Sort*/
	    	
	    	//Average Case:
	    	int total = 0;
	    	
	    	int insertionTime = 0;
	    	
	    	for (int r = 0; r<runs; r++) {
	    		int[] data = newGen.Generate();
	    		InsertionSort sort = new InsertionSort();
	    		
	    		long start = System.nanoTime();
	    		sort.sorter(data);
	    		long end = System.nanoTime();
	    		
	    		insertionTime += end - start;
	    		total += sort.getCount();
	    		
	    	}
	    	double mean = total / (double) runs;
	    	double insertionTimeInMills = insertionTime / (double) runs / 1000000.0;
	    	
	    	//Best Case:
	    	int[] sortedList = newGen.Generate();
	    	InsertionSort first = new InsertionSort();
            first.sorter(sortedList);

            InsertionSort bestSorter = new InsertionSort();
            bestSorter.sorter(sortedList);
            int best = bestSorter.getCount();
            
            //Worst Case:
            int[] reversed = new int[sizes[k]];
            for (int i = 0; i < sizes[k]; i++) {
                reversed[i] = sortedList[sizes[k] - 1 - i];
            }
            InsertionSort worstSorter = new InsertionSort();
            worstSorter.sorter(reversed);
            int worst = worstSorter.getCount();
            
            
            //All of them printed out:
            
            System.out.println("Insertion Sort -----");
            System.out.println("Current Size: " + sizes[k]);
            System.out.println("Average Case: " + mean);
            System.out.println("Best Case: " + best);
            System.out.println("Worst Case: " + worst);
            System.out.println("Mean Time in milliseconds: " + insertionTimeInMills);
         

            System.out.println("--------------\n");
            
            
 			/*Merge Sort*/
            
            //Average Case:
            int mergeTotal = 0;
            
            int mergeTime = 0;
            
            for (int r = 0; r < runs; r++) {
            	int[] mergeData = newGen.Generate();
            	MergeSort mergeSort = new MergeSort();
            	
            	long start = System.nanoTime();
            	mergeSort.split(mergeData);
            	long end = System.nanoTime();
            	
            	mergeTime += end - start;
            	mergeTotal += mergeSort.getCount();
            }
            double mergeMean = mergeTotal / (double) runs;
            double mergeTimeInMills = mergeTime / (double) runs / 1000000.0;
            
            //Best Case: 
            int[] mergeSortedList = newGen.Generate();
            MergeSort beforeSort = new MergeSort();
            beforeSort.split(mergeSortedList);          // list is now sorted; ignore this count

            MergeSort mergeBestSorter = new MergeSort();
            mergeBestSorter.split(mergeSortedList);  
            int mergeBest = mergeBestSorter.getCount();
            
            //Worst Case:
            WorstCaseForMerge setter = new WorstCaseForMerge();
            setter.setUp(mergeSortedList);
            MergeSort mergeWorstSorter = new MergeSort();
            mergeWorstSorter.split(mergeSortedList);  
            int mergeWorst = mergeWorstSorter.getCount();
            
            
            System.out.println("Merge Sort =====");
            System.out.println("Current Size: " + sizes[k]);
            System.out.println("Average Case: " + mergeMean);
            System.out.println("Best Case: " + mergeBest);
            System.out.println("Worst Case: " + mergeWorst);
            System.out.println("Mean Time in milliseconds: " + mergeTimeInMills);
            System.out.println("===============\n\n");
	     }
		
		
	}
  	
	

}
