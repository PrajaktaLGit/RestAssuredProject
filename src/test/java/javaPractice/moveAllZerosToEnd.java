package javaPractice;

import org.testng.annotations.Test;

import io.opentelemetry.semconv.SemanticAttributes.SystemNetworkDirectionValues;

import java.util.*;
import java.util.Map.Entry;

public class moveAllZerosToEnd {
	
		@Test
	    public void findLargestNumber()
	    {
	    	
	    	int [] input = {1,206,506,506,3};
	    	
	    	int max=0;
	    	
	    	for(int num :input)
	    	{
	    		
	    		if(num>max)
	    		{
	    			max=num;
	    		}
	    		else if(num==max)
	    		{
	    			max=num;
	    		}
	    	}
	    	
	    
	    	/*
	    	for(int i=0;i<input.length;i++)
	    	{
	    		for(int j=0;j<input.length-1-i;j++)
	    		{
	    			
	    			if(input[i]>input[j])
	    			{
	    				max = input[i];
	    			}
	    			else
	    			{
	    				max = input[j];
	    			}
	    		}
	    		
	    		
	    	}*/
	  //  	System.out.println("max is "+max);
	    	
	     	System.out.println("max is "+max);
	    }
		
		@Test
		public void findSecondMax()
		{
			
			int[] input = {3,4,5,6,3};
			
			int max =0;
			int secondMax =0;
			
			for(int num :input)
			{
				
				if(num>max)
				{
					 secondMax=max;
					 max= num;
					// System.out.println("In if loop secondMAx is "+secondMax+"and max is "+num);
				}
				
			
			}
			
			System.out.println("second max is "+secondMax);//second max is 5
		}
		@Test
		public void method1() {
			
			//move all zeroes to the end
			int[] inputArr = {3,9,0,9,0,9};
			
			int[] result = new int[inputArr.length];
			
			int backEntry = result.length;
			int frontEntry= 0;
			for(int i=0;i<inputArr.length;i++)
			{
				
				if(inputArr[i]== 0)
				{	
					result[backEntry-1] = inputArr[i];
					backEntry--;
				}
				else
				{
					result[frontEntry]= inputArr[i];
					if(i<result.length)
						frontEntry++;
				}
				
			}
			System.out.println(" result is "+Arrays.toString(result));
}
		@Test
		public void rotateArray() {
			
			//Rotate array to the left by K position
			int[] input = {1,2,3,4,5,6,7};
			
			//int k = 2;
			
			//int[] result = new int[input.length];
			StringBuilder result = new StringBuilder();
			int index=0;
			//int k=2;
			//System.out.println("result length " +result.length);
			for(int i =0;i<input.length;i++)
			{
				
				for(int  k=2;k<input.length-2;k++)
				{
					
					result.append(input[k]);
				}
				
			
				/*
				 	result.append(input[k]);
				 	System.out.println("k is "+k);
					 System.out.println("Element at k is "+input[k]);
					 
					 k =k+2;
					 System.out.println("now k is "+k);
					 if(k>=input.length)
					 {
						 System.out.println("in if loop k is "+k);
						 break;
					 }*/
					 
			}
			result.append(input[1]);
			result.append(input[0]);
			System.out.println(" Result is "+result.toString());
			
		}
		@Test
		public void uniqueNumbers() {
			int [] input = {3,4,5,6,7,3,4};
			 
			
			Map<Integer,Integer> result = new HashMap<>();
			
			for(int num : input)
			{
				int value=result.getOrDefault(num,0);
				result.put(num, value+1);
				
			}
			
			for(int num :input)
			{
				if(result.get(num)==1)
				{
					
					System.out.println(" Unique element is "+num);
				}
				
			}
		    for(int key:result.keySet())
		    {
		        int value=result.get(key);
		        System.out.println("key "+key+" value is "+value);
		    }
			for(Entry<Integer,Integer> entry : result.entrySet())
			{
				if(entry.getValue()==1)
				{
					System.out.println(" Unique element in Hashmap is "+entry.getKey());
			}}
			
		}
		
		@Test
		public void iteratorHashMap()
		{
			HashMap<String, Integer> hm
            = new HashMap<String, Integer>();
			 hm.put("GeeksforGeeks", 54);
		        hm.put("A computer portal", 80);
		        hm.put("For geeks", 82);

		        // Printing all elements of HashMap
		        System.out.println("Created hashmap is" + hm);
		        
		     // Getting an iterator
		       Iterator hmIterator= hm.entrySet().iterator();
		       
		       while(hmIterator.hasNext())
		       {
		    	  Map.Entry mapElement = (Map.Entry) hmIterator.next();
		    	  int value = (int)mapElement.getValue();
		    	  System.out.println(" value is "+value);
		       }
			
		}
		
		@Test
		public void removeDuplicates() {
		//	int [] input = {3,4,5,6,7,3,4};
			String[] input = {"India", "US","Canada","UK", "India", "uk"}; 
			
			//Set<Integer> result = new LinkedHashSet<>();
			 Set<String> result = new LinkedHashSet<>();
			 
			 Set<String> lowerCaseResult = new LinkedHashSet<>();
			 
			 for(String num : input)
			 {
				 if(lowerCaseResult.add(num.toLowerCase()))
				 {
					 result.add(num);
				 }
			 }
			
			 System.out.println("Result is"+result);
			 
			 
			 System.out.println("Lower case is"+lowerCaseResult);		 
			
		}
		
		@Test
		public void countAndAddDigit()
		{
			//count all digits and add them
			String input = "AC1D4FG";
			
			char[] chArr = input.toCharArray();
			int count =0;
			for(char ch : chArr)
			{
				
				if(Character.isDigit(ch))
				{
					int intValue = ch-'0';
					
					int intvalue1 = Integer.parseInt(String.valueOf(ch));
					 
					System.out.println(" intValue is"+intvalue1);
					count = count + intValue;
				}
			}
			
			System.out.println(" Count is "+count);
			
			
		}
		
		@Test
		public void countDuplicateChar()
		{
			
			String input ="aaaaaa";
			
			Map<String,Integer> resultMap = new LinkedHashMap<>();
			
			char[] chArr = input.toCharArray();
			
			for(char ch : chArr)
			{
				
				
				String key = String.valueOf(ch);//Convert char to String
				int value = resultMap.getOrDefault(key,0);//Search in the map for the string key
				resultMap.put(key, value+1);
			}
			
			for(Map.Entry<String,Integer> entry : resultMap.entrySet())
			{
				if(entry.getValue()>1)
				{
					System.out.println("Duplicate Character is "+entry.getKey()+
					"value is "+entry.getValue());
				}
				
				System.out.println(entry.getKey());
				System.out.println(entry.getValue());
			}
		}
		
		@Test
		public void countFreqOfEachWord()
		{
			String input= "Cat Dog Cat cat dog";
			
			String[] inputArr = input.split(" ");
			
			Map<String,Integer> result = new LinkedHashMap<>();
			
			for(String name: inputArr)
			{
					int value = result.getOrDefault(name, 0);
					
					result.put(name, value+1);
			}
			
			for(Map.Entry<String,Integer> entry : result.entrySet())
			{
				//if(entry.getValue()>1)
				//{
					
					System.out.println("Count of Value "+entry.getKey());
					System.out.println("is "+entry.getValue());
				//}
				
			}
		}
		@Test
		public void removeDuplicateChar()
		{
			
		    String input ="Programming";
		    
		    Set<Character> result= new LinkedHashSet<>();
		    char[] chArr = input.toCharArray();
		    StringBuilder resultStr = new StringBuilder();
		    for(char ch : chArr)
		    {
		    	 result.add(ch);
		    }
		   //String resultStr= result.toString();
		    
		    Iterator<Character> itr =result.iterator();
		    
		    while(itr.hasNext())
		    {
		    		resultStr.append(itr.next());
		    }
		   /*for(char ch: result)
			   {
			   resultStr.append(ch);
			   }*/
		   List<Character> list = new ArrayList<>(result);
		   
		   for(char ch : list)
		   {
			   System.out.println(ch);
			  
		   }
		    System.out.println("Result is "+resultStr);
		}
		@Test
		public void sortAList()
		{
			List<Integer> input =  Arrays.asList(100,20,30,5,2,1);
			
			Collections.sort(input);
			
			//bubble sort 
			for(int i =0;i<input.size();i++)
			{
				for(int j=0;j<input.size()-i-1;j++)
				{
					int current= input.get(j);//j 0 - 100
					int next =input.get(j+1);//j 1 20
					 if(current>next)
						{
						//int temp= current;
						input.set(j,next );
						input.set(j+1, current);
						}
				}			
				
			}
			System.out.println(input);
		}
		
		@Test
		public void findDuplicateChar()
		{
			
			String input ="stress";//"test";
			
			Set<Character> result = new LinkedHashSet<>();
			
			char[] chArr =input.toCharArray();
			
			for(char ch: chArr)
			{
				
				if(!result.add(ch))
				{
					System.out.println("Duplicate character is "+ch);
				}
				else 
					System.out.println("non repetive char is "+ch);
			}
		}
}
