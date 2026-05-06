package javaPractice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.testng.annotations.Test;

public class DifficultStringQuestions {

	@Test
	public void findAllPermutatinOfAString()
	{
		//Find all permutations of a string
		String input = "abcd";
		//Expected outcome
		//acb bac bca cab cba
		StringBuilder result = new StringBuilder();
		StringBuilder temp ;
		//String temp=input;
		for(int i =0;i<input.length();i++)
		{
			String fixedCh = input.substring(i,i+1);
			//System.out.println("fixed ch is "+fixedCh);
			 
			temp = new StringBuilder(input);
			//System.out.println("new temp is "+temp);
			
			temp.deleteCharAt(i);
			
			//System.out.println("temp is "+temp);
			StringBuilder tempReverse=new StringBuilder(temp).reverse();//temp has ca
			
			result.append(fixedCh).append(temp);
			 
			 System.out.println("Result is "+result);
			 
			 result.setLength(0);//getting a new stringbuilder
			 result.append(fixedCh).append(tempReverse);
			 
			 System.out.println("Result is "+result);
			 result.setLength(0);
			}
			//alternate All Substrings
		String s="abc";  
		for(int	i=0;i<s.length();i++)
			{
			for(int j=i+1;j<=s.length();j++)
				System.out.println(s.substring(i,j));
			}
			
		}
		
		
		@Test
		public void strBuilderDelete()
		{
			
			StringBuilder input = new StringBuilder("1234");
			
			
			input.deleteCharAt(0);
			System.out.println("input is "+input);
			
			input.deleteCharAt(2);
			System.out.println("input is "+input);
			
		}
		
		@Test
		public void Convertstringtointege()
		{
			//Convert string to integer without Integer.parseInt()
			String input ="1234";
			int result =0;
			
			for(char ch: input.toCharArray())
			{
				int digit =ch - '0';
				result = result*10 + digit;//result is 0 in starting , so result becomes
				//0*10 +1 = 1(the first digit)
				//in next loop , result is 1 , so now result becomes 1*10+2 = 12
			 System.out.println("result mid is "+result);
	
			}
			System.out.println("result is "+result);
		
		}
		@Test
		public void convertStringToCharArray()
		{
			//Convert String to char[] without .toCharArray()
			String input ="abc";
			char[] chArr= new char[input.length()];
			for(int i=0;i<input.length();i++)
			{
				
				chArr[i]=input.charAt(i);
			}
			
			System.out.println(chArr);
		}
		
		@Test
		public void findLongestCommonPrefix()
		{
			//Find longest common prefix in an array of strings
			
			String[] input = { "flower", "flow", "flight" };
			String result = "";
			for(int i=0;i<input.length;i++)
			{
				//char chOfFirstStr = input[0].charAt(i);
				String chOfFirstStr= input[i].substring(i,i+1);
					for(int j=1;j<input.length-1;j++)
					{
						String chOfSubSequentStr= input[j].substring(i,i+1);
						if(chOfSubSequentStr.equals(chOfFirstStr))
						{
							result = result+chOfFirstStr;
						}
						else {
							break;
						}
					}
			}
			System.out.println(" result is "+result);
		}
		@Test
		public void convertNoToWords()
		{
			
			//Convert a number to words (e.g., 123 → One Hundred Twenty-Three)
			//to try again
			int input = 123;
			
			String result ="";
		    String[] ones = {
		            "", "One", "Two", "Three", "Four", "Five",
		            "Six", "Seven", "Eight", "Nine"
		        };

		        String[] teens = {
		            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
		            "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
		        };

		        String[] tens = {
		            "", "", "Twenty", "Thirty", "Forty",
		            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
		        };
		        
		        String onesDigit = ones[input/100] + " hundread";
		        int num =input%100;
		    	String tensString="";
		 
		        if(num<100)
		        {
		        	
		          tensString = tens[num/10];
		        }
		        
		        String onesString = ones[num%10];
		        
		    
			
			System.out.println("result "+onesDigit+ " "+tensString+ " "+onesString);
		
			
		}
		
		
		@Test
		public void numberPlaces()
		{
			int num = 4321;
			
			System.out.println("ones place is "+num%10);
			int temp = num/10; //432
			
			System.out.println("tens place is "+temp%10);
			
			int temp1 = temp/10;//43
			
			System.out.println("Hundread place is "+temp1%10);
			
			int temp2  =temp1/10;//4
			System.out.println("thousand place is "+temp2);
			
		 
		}
		@Test
		public void findCommonCharactersBetween2Strings()
		{
			//Find common characters between two Strings
			String str1= "Hello";
			String str2= "abc";//"HiHello";
			String result ="";
			Set<String> set = new LinkedHashSet<>();
			for(int i =0;i<str1.length();i++)
			{
				//char ch = str1.charAt(i);
				String str = str1.substring(i,i+1);
				 for(int j=0;j<str2.length();j++)
				 {
					 
					 if(str2.contains(str))//contains take string
					 {
						// result = result+ str + " ";
						 set.add(str);//we want only one instance of unique characters

					 }
				 }
				
			}
			System.out.println("Commong characters are "+set);
		}
		
			@Test
		   public void sortCharacters()
		   {
			   
			   //Sort characters in a String
			   String input ="cba";
			   char[] chArr = input.toCharArray();
			   String result ="";
			   char temp;
			   
			   Arrays.sort(chArr);
			   System.out.println(new String(chArr));
			   for(int i=0;i<chArr.length;i++)
			   {
				 //Compare EVERY element with others (not just next one)
				   for(int j=0;j<chArr.length-i-1;j++)
				   {   char firstCh=chArr[j];
					   char subSequentCh = chArr[j+1];
					   if(firstCh>subSequentCh)
				   	{
						 temp=chArr[j];
					    chArr[j]=subSequentCh;
					    chArr[j+1]=temp;
				   	}	
				   }
			   }
			   System.out.println("Result is "+new String(chArr));
			   for(char ch:chArr)
			   {
				   System.out.println(ch);
			   }
			  
		   }
			@Test
			public void reverseAString()
			{
				String input ="Hello";
				
				char[] chArr= input.toCharArray();
				String result ="";
				//int j=chArr.length-1;
				for(int j =chArr.length-1;j>=0;j--)
				{
					result=result+chArr[j];
					
				 
				}
				System.out.println("result is "+result);
			}
			@Test
			
			public void StringIndexOf()
			{
				String input ="automatoon";
				System.out.println(input.indexOf("toon"));
				
				System.out.println(input.indexOf("a",3));
				
				System.out.println(input.indexOf("x"));
				System.out.println(input.indexOf('a'));
			}
		
			@Test
			public void longestUniqueSubstring() {
				
				//unique word
				String input="I I love love java";
				List<String> str=Arrays.asList(input.split(" "));
				
				
				java.util.Set<String> set=new
						java.util.LinkedHashSet<>(str);
				
				System.out.println(String.join
						(" ",set));
				
				String s="abcabcbb";
				String res="";
				for(int i=0;i<s.length();i++)
				{
					String temp="";
					for(int j=i;j<s.length();j++)
					{
						char ch = s.charAt(j);
						if(temp.indexOf(ch)!=-1)//means temp contains ch
						{
							break;	
						}
						temp=temp+ch;
					}
					if(temp.length()>res.length())
					{
						res=temp;
					}
							
				}
				System.out.println(res);
				
				//char to int
			//char ch ='a';
				//int n = ch-'0';
				//System.out.println("n is "+n);
				String s1="a3b2"; 
				for(int	i=0;i<s1.length();i+=2)
				{ 
				char ch=s1.charAt(i);
				
				int n=s1.charAt(i+1)-'0';
				System.out.println("n is "+n);
				for(int 	j=0;j<n;j++)
				System.out.print(ch); 
				
				}
				//check if input string contains all letters from alphabet
				String input1 ="abcdefgh";
				for(char ch='a';ch<'z';ch++)
				{
					//System.out.println("Char "+ch);
					if(input1.indexOf(ch)==-1)
					{
						System.out.println("char "+ch+ " is not present ");
					}
				}
				
				int[] cnt = new int[128];
				
				System.out.println("cnt 1 value is "+cnt[11]);
						
				HashSet<Integer> hashset = new HashSet<>();
				boolean addedStatus=hashset.add(1);
				System.out.println("addedStatus" +addedStatus);
				hashset.add(2);
				hashset.remove(1);
				System.out.println(hashset.add(2));
				Integer[] arr = new Integer[2];
				
				
				//Integer[] arr =(Integer[])hashset.toArray();
				hashset.toArray(arr);
				System.out.println("this is sest "+set);
				System.out.println("ths is array "+arr); 
				
				LinkedList<Integer> lst = new LinkedList<>();
				lst.add(10);
				lst.add(20);
				lst.remove(0);
				System.out.println(lst);
				lst.poll();
				
			}
	}//end of class

