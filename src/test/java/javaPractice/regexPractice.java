package javaPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

public class regexPractice {
		@Test
		public void findDigitsInString()
		{
			
			String input = "AB123CD";
			
			//String strarr = input.replaceAll("\\D", "");//
				String[] strarr1= input.split("\\D+");
				int count = 0;
			for(String s :strarr1)
			 {
			 
			 	System.out.println(s);
			 }
				
			//System.out.println(count);
		}
		
		@Test
		public void addDigitsinString()
		{
			
			String input = "123ABCD";
			
			char[] chArr = input.toCharArray();
			int count =0;
			for(char ch : chArr)
			{
				
				if(Character.isDigit(ch))
				{
					int intValue = Character.getNumericValue(ch);
					System.out.println(intValue);
					count+=intValue;
				}
				
			}
			System.out.println(count);
		}
		@Test
		public void digitsRegex()
		{
			
			//String input = "123Apple123Banana";
			
			//String input = "Apple123Banana321";
			String input = "Sri123Vidya456";
			//String[] digitArr = input.split("\\d+");
			//SString[] strArr = input.split("\\D+");
	        StringBuilder result = new StringBuilder();
	        StringBuilder temp = new StringBuilder();
	        
			char[] charr = input.toCharArray();
			
			for(char ch :charr )
			{
				if(Character.isDigit(ch))
				{
				temp.reverse();
				result.append(temp);
				result.append(ch);	
				temp.setLength(0);
				}
				else 
					if (Character.isLetter(ch))
					{
						temp.append(ch);
						
					}
				
			}
			//if(!Character.isDigit(temp.charAt(0)))
			//{result.append(temp.reverse());}
			System.out.println(" result is "+result);
		}
		
		@Test
		public void CommonchafromtwoStrings()
		{
			String str1 = "abcsdef";
			String str2 = "azsssqw";
			
			char[] charr1 = str1.toCharArray();
			char[] charr2 = str2.toCharArray();
			
			//List<char>  list = Arrays.asList(charr2);
			List<Character> list = new ArrayList<>();

			for (char ch : charr2) {
			    list.add(ch);
			}
			System.out.println("list"+ list.toString());
			for(char ch : charr1)
			{
				 if(list.contains(ch))
				 {
					 System.out.println("Common Char is "+ch);
				 }
			}
			
		}
		@Test
		public void anagramChecking()
		{
			
			String str1 = "rajeev";
			String str2 = "veejer";
			
			char[] charr1 = str1.toCharArray();
			char[] charr2 = str2.toCharArray();
			
			Arrays.sort(charr1);
			Arrays.sort(charr2);
			
			if(Arrays.equals(charr1, charr2))
			{
				System.out.println(" anagram");
			}
		}
		@Test
		public void seperateWordsAndDigits()
		{
			
			 String s = "apple123banana456cherry";
		      
		        // Split by one or more digits
		        String[] strArray = s.split("\\d+"); 
		        
		        String[] digitArray = s.split("\\D+");
		        
		        System.out.println(Arrays.toString(strArray));
		         
		        System.out.println(Arrays.toString(digitArray));
		         
		        
		}
		@Test
		public void testmethod()
		{
			//String str = "Hello";
			String str = "Hi There";
			  int size = str.length();
			  StringBuilder result = new StringBuilder();
			    StringBuilder temp = new StringBuilder();

			  if(size<3)
			  {
			    System.out.println( str.toUpperCase());
			  }
			  else
			  {
			    String firstSubString = str.substring(0,size-3);
			    
			    //size 5 
			    //0 1 2 3 4
			    //H e l l o
			    int startIndex = size-3;
			    int endIndex = size;
			    System.out.println("startIndex is "+startIndex+ "endIndex is  "+endIndex);
			    String lastsubString = str.substring(startIndex,endIndex);
			    System.out.println(lastsubString);
			    temp.append(firstSubString);
			    temp.append(lastsubString.toUpperCase());
			    
			    result.append(temp);
			    System.out.println(result);
			  }
		}
		@Test
		public static void everyNth()
		{
			String str ="Miracle";
			 char[] charr = str.toCharArray();
			 
			 int n =2;
			  StringBuilder result = new StringBuilder();
			  
			  StringBuilder temp = new StringBuilder();
			    char value1 = charr[0];
			    char value2 = '0';
			    if(n< str.length())
			    {
			      for(int i = n ;i<charr.length;i++)
			    {  
			       value2 =charr[i];
			       temp.append(value2);
			       i = i+n-1;
			    }
			    
			  }
			  
			  result.append(String.valueOf(value1));
			  result.append(temp);
			  
			  System.out.println(result);
		}
		
		@Test
		public void comparison()
		{
			
			String input = "AAaaBBbb";
			
			char[] chArr = input.toCharArray();
			Map<Character, Integer> resultmap = new LinkedHashMap<>();
			
			for(char ch: chArr)
			{
				
				resultmap.put(ch, resultmap.getOrDefault(ch,0)+1);
			}
			for(char ch: chArr)
			{
				//System.out.println(resultmap.get(ch));
				//resultmap.get
			}
			for(Map.Entry<Character, Integer> entry :resultmap.entrySet())
			{
				
				System.out.println("Value is "+entry.getKey()+" and key is "+ entry.getValue());
			}
		}
		@Test
		public void doubleX()
		{	
			String str ="xaaaaaaxx";
			
			boolean count  = false;
			
			int index =str.indexOf('x');//gives index of first occurance 
			int index1 = str.lastIndexOf('x', 2);
			int index2= str.indexOf("x", 2);
			System.out.println(" index of first x is "+index);
			char nextChar =str.charAt(index+1);
			
			if(nextChar == 'x')
			{
				System.out.println(nextChar);
				count = true;
			}
			else count =false;
			System.out.println("index2 is "+index2);
		} //method body
		
		@Test
		public void stringBits()
		
		{ 	
			String str = "abcdefgh";
			 String result = "";
			  //result.append(str.charAt(0));
			 
			// System.out.println("substring is "+str.substring(0,1));
			  int count = 0;
			  
			  for(int i =0;i<str.length();i+=2)
			  
			    {
				  System.out.println("i is "+i);
			      result = result+str.substring(i,i+1);
			      System.out.println("result is "+result);
			    }
			  
			  System.out.println(result);
		}
		
		@Test
		public void wordCount()
		{
			//wordCount(["a", "b", "a", "c", "b"]) → {"a": 2, "b": 2, "c": 1}
			String[] wordCount = {"a", "b", "a", "c", "b"};
		    Map<String,Integer> map = new HashMap<>();

		    for(String str:wordCount)
		    
		    {
		      int value = map.getOrDefault(str,0);
		       map.put(str,value+1);
		     // map.put(value, key+1);
		    }
		    
		    System.out.println(map);
			
		}
		@Test
		public void firstChar()
		{
		       Map<String,String> map = new HashMap<>();
		       	//String[] strings= {"salt", "tea", "soda", "toast"};
		       	
		       	String[] strings= {"aa", "bb", "cc", "aAA", "cCC", "d"};
		     //  if (strings.length ==0)
		       // return map;
		        
		        String firstLetter ="";
		        
		        for(int i=0;i<strings.length;i++)
		        {
		          String str = strings[i];
		          
		          firstLetter = str.substring(0,1);
		           System.out.println("in i loop, str is "+str +"*****");
		           for(int j =i;j<strings.length-1;j++)
		           {
		             String firstLetterOfAnotherWord =  strings[j+1].substring(0,1);
		             System.out.println("in j loop, str is "+strings[j+1]);
		             if(firstLetter.equals(firstLetterOfAnotherWord))
		               {
		            	 	System.out.println("putting into map"+strings[i]+strings[j+1 ]);
		                 map.put(firstLetter, strings[i]+strings[j+1]);
		                 break;
		               }
		           }
		           
		           
		        }
		        System.out.println(map);
		}
		@Test
		public void wordMultiple()
		{
			//wordMultiple(["a", "b", "a", "c", "b"]) → {"a": true, "b": true, "c": false}
			String[] strings = {"a", "b", "a", "c", "b"} ; 
			Map<String,Boolean> map = new HashMap<>();
			Map<String,Integer> temp = new HashMap<>();
			    String first="";
			    String repeat= "";
			    boolean seen = false;
			   
			    for(String s: strings)
			    {
			    	  int value =temp.getOrDefault(s, 0);
			    	  temp.put(s, value+1);	    	  
			    }
			    for(String s: strings)
			    {
			    	if(temp.get(s)>1)
			    		{
			    		map.put(s, true);
			    		}
			    	else if(temp.get(s)==1)
			    	{
			    		map.put(s, false);
			    	}
			   	}
			    System.out.println(map);
			    
			    //Alternative
			    Map<String,Boolean> map1 = new HashMap<>();
			    for(String s :strings)
			    {
			    	//if not repeating then set as false
			    	if(!map1.containsKey(s))
			    	{
			    		map1.put(s, false);
			    	}
			    	//if found repeating but its set as false then change it to true
			    	else if(map1.get(s).equals(false))
			    		{
			    		map1.put(s, true);
			    		}
			    }
			    
			    	System.out.println("map1 "+map1);
		}
		
		@Test
		public void wordAppend()
		{
			//wordAppend(["a", "b", "b", "a", "a"]) → "ba"
			String[] strings= {"a", "b", "b", "a", "a"};
			  Map<String,Integer> map = new HashMap<>();
			  String result ="";
			  for(String s :strings)
			  {
			    int value = map.getOrDefault(s,0);
			    map.put(s,value+1);
			    
			    if(map.get(s) % 2 ==0)
			    {
			    	 result = result+s;
			    }
			  }
			 
			  System.out.println("result is"+result);
		}
}//class body
