package javaPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class IntegerPrograms {
		@Test
		public void reverseANumber() {
			
	        System.out.println("Try programiz.pro");
	         //Reverse a number
	         int input = 12345;
	         
	         String str = String.valueOf(input);
	         StringBuilder sBldr = new StringBuilder(str);
	         sBldr.reverse();
	         int result= Integer.parseInt(sBldr.toString());//String to Integer
	  
	        System.out.println(result);
	        
	        //Palindrome a number
	         int int1 = 12345;
	         int int2 = 54321;
	         
	         String str1 = String.valueOf(int1);//Intger to String
	         StringBuilder sBldr1 = new StringBuilder(str1);
	         sBldr1.reverse();
	         
	         String str2 =String.valueOf(int2);//Integer to String 
	         
	         if(str2.equals(sBldr1.toString()));
	         {
	               System.out.println("Palindrome");
	         }
	         
	         
	         //Swap two numbers without third variable
	         int a = 10;
	         int b = 5;
	         
	           a = a+b; //15
	           b= a-b; //15-5 10
	           a = a-b;//15-10 5
	         
	         System.out.println(a);
	          System.out.println(b);
	          
	          
	        //sum of digits of a number
	          int i = 123;
	          int sum =0;
	          String strVal = String.valueOf(i);
	          char[] chArr = strVal.toCharArray();
	          
	          for(char ch: chArr)
	          {
	              int value = ch -'0';//Character to Integer
	              sum+= value;
	          }
	   
	         System.out.println(sum);
	         
	         //Alternate - sum of digits of a number
	         //sum of digits of a number
	         int num = 123;
	       
	         int onesplacedigit = num%10;//3
	         int twoDigit = num/10;//12
	         
	         int tensPlaceDigit = twoDigit%10;//2
	         int hunderdPlaceDigit = twoDigit/10;//1
	         
	         int sumOfDigits = onesplacedigit+tensPlaceDigit+hunderdPlaceDigit;
	  
	        System.out.println(onesplacedigit);
	      System.out.println(tensPlaceDigit);
	      System.out.println(sumOfDigits);
	  
		}//end of method
		
		@Test
		public void failTest()
		{
			Assert.assertTrue(false);
			//This test will fail and it will be added to testng-failed.xml by maven surefire plugin
			//right click and run it as TestNg suite
		}
		
		
}//end of class
