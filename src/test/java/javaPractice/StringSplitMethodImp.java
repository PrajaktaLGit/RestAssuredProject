package javaPractice;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import org.testng.annotations.Test;

public class StringSplitMethodImp {
	@Test
	public void reverseString()
	{
		int[] arr = new int[3];
		System.out.println(arr[0]);
		
		String input = " Java  is easy";
		//char[] charr = input.toCharArray();
		String[] strArray = input.trim().split("\\s+"); //use this to remove multiple spaces. This creates 4 words using leading space
		StringBuilder result = new StringBuilder();
		for(int i=strArray.length-1;i>=0;i--)
		{
			result.append(strArray[i]);
			System.out.println("i is "+i +"word is "+strArray[i]);
			if(i!=0)
			{result.append(" ");}
		}
		
		 
			System.out.println(result.toString());
			
			//Count words
			
			System.out.println("word count is "+strArray.length)	;
		 
	}
	
	@Test
	public void countWordsWithoutSplit()
	{
		
		String input = "  java is easy ";
		String inputTrim = input.trim();
		int count = 0;
		boolean word = false;
		
		for(int i = 0;i<inputTrim.length();i++)
		{
			
			char ch= inputTrim.charAt(i);
			if(Character.isLetter(ch))
			{
				word =true;
			}
			else
				if(ch == ' ')
					
				{
					word = false;
					count++;
				}
			 
		}
		
		System.out.println(" count is "+count);
	}//method end
	
		@Test
		public void countDuplicateWords()
		{
			String input ="java is is easy java";
			
			// char[] chArr = input.toCharArray();
		   String[] strArray=	input.split(" ");
			 
			 Set<String> set = new LinkedHashSet<String>();
			 
			 for(String str:strArray)
			 {
				 if(!set.add(str))
				 {
					 System.out.println("Duplicate word is"+str);
				 }
			 }
			 System.out.println("Unique words are "+set);//Unique words are [java, is, easy]
			 
			 System.out.println(String.join(" ",set));//java is easy
			 
		
			 
		}
		@Test
		public void removeDuplicateLetters()
		{
			//	 //Alternate method to remove duplicates
			String s="programming";
			String result="";
			
			for(char ch: s.toCharArray())
			{
				//result.contains(ch); //contains takes a string. May use substring method to retrieve string
				if(result.indexOf(ch)==-1)
				{
					result = result+ch;
				}
			}
		 
			System.out.println("result is "+result);
		}
		
		@Test
		public void firstNonRepeatingChar()
		{
			String s="aabbcd";
			char[] chArr = s.toCharArray();
			
			for(char ch: chArr)
			{
				if(s.indexOf(ch)==s.lastIndexOf(ch))//first and last index is same means the char is unique
				{
					System.out.println(ch);
					break;//got the first non-repeating char so break the loop
				}
			}
			
			//first repeating char
			String input ="abca";
			
			for(int i=0;i<input.length();i++)
			{
				char ch = input.charAt(i);
				System.out.println("ch is "+ch +" index is "+input.indexOf(ch));
				if(input.indexOf(ch)!=i)
				{
					System.out.println("first repeating char is "+ch);
					break; 
					
				}
			}
		}
		@Test
		public void mostFrequentWord()
		{
			
			String input ="apple banana apple orange banana apple";
			Map<String,Integer> map = new LinkedHashMap<>();
			String[] strArray=	input.split(" ");
			int count =0;
			int max =0;
			String result="";
			 for(String str:strArray)
			 {
				 int value = map.getOrDefault(str,0);
				 map.put(str,value+1);
			 }
			 
			 for(String key :map.keySet())
			 {
				 count = map.get(key);
				 if(count>max)
				 {
					 max=count;
					 result= key;
				 }
			 }
			 int num = Integer.parseInt("10");
			 String.valueOf('a');
			// Character.
		
			 System.out.println("Most frequent word is "+ result + "freq is "+max);
			 //input.replace(0, 0)
		}
		
		@Test
		public void shortestWord()
		{
			String s ="I love automation testing";
			//String min = s.split(" ")[0];
			String min="A";
			System.out.println("min length "+min.length());
			for(String w:s.split(" "))
			{
				System.out.println("w is "+w);
				if(w.length()<=min.length())
				{
					min=w;
					System.out.println("min becomes "+min);
				}
			}
					System.out.println("result is "+min);
		}
		
		@Test
		public void frequencyOfChar()
		{
			String s="hello";
			int length = s.length();
			char ch ='l';
			String chStr=String.valueOf(ch);
			s=s.replace(chStr, "");
			int newLength = s.length();
			System.out.println("frequence of l is "+(length-newLength));
			
		}
		
		@Test
		public void compressString()
		{
			//Input: "a a b b b c"
				//Output: "a2 b3 c1"
			String input ="a a b b b c";
			Map<String,Integer> map = new LinkedHashMap<>();
			String[] strArray=	input.split(" ");
			StringBuilder result = new StringBuilder();
			 for(String str:strArray)
			 {
				 int value = map.getOrDefault(str,0);
				 map.put(str,value+1);
			 }
			 for(String key :map.keySet())
			 {
				 int value = map.get(key);
				 result.append(value);
				 result.append(key);
			 }
			 
			 System.out.println(result);
		}
}//class end 
