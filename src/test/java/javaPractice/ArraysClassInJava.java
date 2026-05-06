package javaPractice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;	
public class ArraysClassInJava {

	@Test
	public void convertArrayintoList()
	{ // Get the Array
        int intArr[] = { 10, 20, 15, 22, 35 };
		
        List list = Arrays.asList(intArr);
        
        System.out.println("List size is "+list.size()); //1 because of primitives
        //System.out.println("list 5th element is "+list.get(4));//Index out of bound exception
       // list.add(0,11);
        System.out.println("list 0th element is "+list.get(0));//random
        
        List<Integer> newList = new ArrayList<>();
        
        for(int i :intArr)
        {
        	newList.add(i);
        }
        System.out.println("newList size is "+newList.size()); //1 because of primitives
        System.out.println("newList 5th element is "+newList.get(4));//Index out of bound exception
        newList.add(0,11);
        System.out.println("newList 0th element is "+newList.get(0));//random
	}
		@Test
		public void arraysBinarySearch()
		{
			  // Get the Array
	        int intArr[] = { 10, 20, 15, 22, 35 };
	        Arrays.sort(intArr);
	        int intKey = 22;
	        // Print the key and corresponding index
	        System.out.println(
	                intKey + " found at index = "
	                + Arrays.binarySearch(intArr, intKey));
	        //BinarySearch works on int array that has to be sorted
	        
		}
		
		@Test
		public void arraysCompare()
		{
	        // Get the Array
	        int intArr[] = { 10, 20, 15, 22, 35 };

	        // Get the second Array
	        int intArr1[] = { 10, 15, 22 };


	        // To compare both arrays
	        System.out.println("int Arrays on comparison: "
	                           + Arrays.compare(intArr, intArr1));
	        
	       // Compares two arrays lexicographically:
	        //returns negative, 0, or positive 
	        //if the first array is smaller, equal, or greater respectively.
	        System.out.println("array is "+ intArr);//array is [I@59af0466
	        System.out.println("array is "+Arrays.toString(intArr));//array is [10, 20, 15, 22, 35]
		}
		}//class end