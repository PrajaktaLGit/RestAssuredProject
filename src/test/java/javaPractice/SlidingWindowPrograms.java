package javaPractice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import org.testng.annotations.Test;

public class SlidingWindowPrograms {
	
	@Test
	public void findLongestSubStringusingHashMap()
	{
		//for Longest Substring Without Repeating Characters. 
		
		String s ="aaabbbcde";
		HashMap<Character, Integer> map = new HashMap<>();

        int left = 0, maxLen = 0, start = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            	System.out.println("Right is "+right+ " ch is "+ch);
            if (map.containsKey(ch)) {
                left = Math.max(left, map.get(ch) + 1);
            	System.out.println(" Inside if loop left is "+left+ " map(ch) +1 is "+map.get(ch)+1);
            }

            map.put(ch, right);

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                start = left;
            }
        }
        		String longestSubString =s.substring(start, start + maxLen);
	        System.out.println("longestSubString is "+longestSubString);	        
	}
	//method end
	
	@Test
	public void findLongestSubstringUsingSet()
	{
		String s="pwwkew";
		Set<Character> set = new HashSet<>();
		int leftPointer = 0;
		int maxLength =0;
		int start=0;//starting index of best substring
		
		for(int rightPointer=0;rightPointer<s.length();rightPointer++)
		{
			char chRight = s.charAt(rightPointer);
			
			while(set.contains(chRight))
			{
				char chLeft = s.charAt(leftPointer);
				set.remove(chLeft);
				leftPointer++;
				
			}
			
			set.add(chRight);
			
			if(rightPointer -leftPointer+1>maxLength)
			{
				maxLength = rightPointer -leftPointer+1;
				start= leftPointer;
			}
			
		}
		System.out.println("start is"+start);
		System.out.println("maxLength is"+maxLength);
		String longestSubString = s.substring(start,start+maxLength);
		System.out.println("longestSubString is"+longestSubString);
		
	}

}//class end
