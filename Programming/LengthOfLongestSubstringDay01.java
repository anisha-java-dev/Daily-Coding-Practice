//Leetcode Problem No.3 
//Longest Substring Without Repeating Characters
package com.Practice;

public class LengthOfLongestSubstring
{
	public int findLength(String s)
	{
		int maxLen=0;
		
		for(int i=0;i<s.length();i++)
		{
			String temp="";
			for(int j=i;j<s.length();j++)
			{
				char ch=s.charAt(j);
				if(temp.indexOf(ch)!=-1)
				{
					break;
				}
				temp=temp+ch;
				if(temp.length()>maxLen)
				{
					maxLen=temp.length();
				}
			}
		}
		return maxLen;
		
	}
	
	public static void main(String[] args)
	{
		LengthOfLongestSubstring l=new LengthOfLongestSubstring();
		int result=l.findLength("abcaabbcc");
		int result2=l.findLength("bbbb");
		int result3=l.findLength("xyxyxyxy");
		
		System.out.println("Length of abcaabbcc is (without repetation): " + result);
		System.out.println("Length of bbbb is (without repetation): " + result2);
		System.out.println("Length of xyxyxyxy is (without repetation): " + result3);
		
	}
	
	
	

}

