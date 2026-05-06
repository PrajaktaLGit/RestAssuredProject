	import java.util.*;
public class JavaProgram {


	 
	    public static void main(String[] args) {
	        String input = "dog dog cat";

	        String[] words = input.split(" ");
	        Map<String, Integer> map = new HashMap<>();

	        // Count frequency
	        for (String word : words) {
	           // map.put(word, map.getOrDefault(word, 0) + 1);
	            map.put(word, map.getOrDefault(word,0)+1);
	        }
	        
	        for(Map.Entry<String, Integer> entry: map.entrySet())
	        {
	        	System.out.println(entry.getKey());
	        	System.out.println(entry.getValue());
	        }
	        // Print all word frequencies
	       /* for (Map.Entry<String, Integer> entry : map.entrySet()) {
	            System.out.println(entry.getKey() + " = " + entry.getValue());
	        }*/
	    }
	}
 
