package javaPractice;

import java.util.ArrayList;

import org.testng.annotations.Test;

public class FibonacciSeries {
	
	@Test
	public void fibonacciSeries()
	{
		//0 1 1 2 3 5 8
		
		int num =1;
		ArrayList<Integer> list = new ArrayList<>();
		
		int a = 0;
		int b= 1;
		
		list.add(a);//1
		//int numNext = 2;
		list.add(b);//2
		//a b next
		//0 1  0+1
		for(int i=0;i<10;i++)
		{
			 int next = a+b;
			 list.add(next);//0 1 1
			 a=b;//1
			 b=next;//1
			 
			
			
		}
		System.out.println("list is"+list.toString());
	}
}
