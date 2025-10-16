package revise;

import java.util.Arrays;
import java.util.Scanner;

public class reversee {
public static void main(String args[]) {
	/*for(char c = 'z';c>='a';c--) {
		System.out.println(c);
	}*/
	
	
	/*int a= 2;
	int b=9;
	char op='*';
	int result;
	switch(op) {
	case '+':
		result = a+b;
		System.out.println(result);
		break;
	case '-':
		result = a-b;
		System.out.println(result);
		break;
	case '*':
		result = a*b;
		System.out.println(result);
		break;
	case'/':
		if(b!=0) {
			result  = a/b;
			System.out.println(result);
			break;
		}
			else {
				System.out.println("ivalid");
				
			}
		}*/
	
	
		/*String s = "java";
		char a = s.charAt(0);
		char  b = s.charAt(3);
		System.out.print(a);
		System.out.print(b);*/
	/*int a = 5383;
	int b = a/1000;
	int c = (a/100)%10;
	int d = (a/10)%10;
	int e = (a%10);
	System.out.println(b+e);
	System.out.println(c-d);*/
	
		/*int a = 10;
		int b =20;
		System.out.println(a++ + ++b); // a= 10 b =21
				System.out.println(a);
				System.out.println(b);*/   
	
	/*int a[] = {0,1,0,3,0};
	int index = 0;
	for(int i =0;i<a.length;i++) {
		if(a[i]!=0) {
			int temp = a[i];
			a[i] = a[index];
			a[index] = temp;
			index++;
		}
	}
	for(int b:a) {
		System.out.println(b);
	}*/
	
	/*int a[] = {1, -1, 0, 2, -3};
	int p = 0, n = 0, z = 0;

	for (int i = 0; i < a.length; i++) {
	    if (a[i] > 0) {
	        p++;
	    } else if (a[i] < 0) {
	        n++;
	    } else {
	        z++;
	    }
	}

	System.out.println("Positive numbers: " + p);
	System.out.println("Negative numbers: " + n);
	System.out.println("Zeroes: " + z);
}}*/
	
	/*int a[] = {1,3,4,6,5};
	int sum = 9;
	for(int i =0;i<a.length;i++) {
		for(int j =0;j<a.length;j++) {
			if(a[i]+a[j]==sum) {
				System.out.println("("+ a[i] +"," +a[j]+")");
			}
		}
	}*/
	
	/*int a[][] = {{1,2,3},
			   {4,5,6},
			   {7,8,9} };
	int primary = 0;
	int secondary =0;
	for(int i = 0;i<a.length;i++) {
		primary +=a[i][i];
		secondary += a[i][a.length-1-i];
	}
		System.out.println(primary);
		System.out.println(secondary);*/
	
	
	/*int a []= {1,2,3,4,5};
	for(int i=a.length-1;i>=0;i--) {
		System.out.println(a[i]);
	}*/
	
	
	/*int n =4;
	for(int i=n;i>=1;i--) {
		for(int j= 1;j<=i;j++) {
			System.out.print ((j)+" ");
		}
	
	System.out.println(" ");
	}*/
	
	
	/*Scanner sc = new Scanner(System.in);
	System.out.println("enter the string");
	String s = sc.nextLine();
	String s1 = sc.nextLine();
	char c1[] = s.toCharArray();
	char c2[] = s1.toCharArray(); bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb
	Arrays.sort(c1);
	Arrays.sort(c2);
	String anagramscheck;
	if(Arrays.equals(c1,c2)) {
		System.out.println("anagram");
		
	}
	else {
		System.out.println("not anagrams");
	}*/
	/*Scanner sc = new Scanner(System.in);
	System.out.println("enter the string");
	String s = sc.nextLine();
	String s1 = sc.nextLine();
	char c1[] = s.toCharArray();
	char c2[] = s1.toCharArray();
	Arrays.sort(c1);
	Arrays.sort(c2);
	String anagrams;
	if(Arrays.equals(c1, c2)) {
		System.out.println("anagrams");
	}
	else {
		System.out.println("not anagrams");
	}*/
	
	
	
	/*String s = "this is a java training";
	String s1[] = s.split(" ");
	StringBuilder res = new StringBuilder();
	for(String word:s1) {
		if(!word.isEmpty()) {
			String capitialized = word.substring(0,1).toUpperCase() + word.substring(1);
			res.append(capitialized);
			
		}
	
		
	}
	System.out.println(res);*/
	
	
	
	/*String s = "madam";
	for(int i =0;i<s.length();i++) {
		char c = s.charAt(i);
		if(s.indexOf(c)==s.lastIndexOf(c)) {
			System.out.println(c);
		}
	}*/
	
	/*String s = "this is a java training";
	String s1[] = s.split(" ");
	StringBuilder res = new StringBuilder();
	for(String word:s1) {
		if(!word.isEmpty()) {
			for(int i = word.length()-1;i>=0;i--) {
				
			
		}			res.append(word.charAt(i));

		}
		}
		System.out.println(res);*/
	
	/*
	String s = "ciu1234";
	for(int i=0;i<s.length();i++) {
		char c = s.charAt(i);
		if(c >= '0' && c <= '9') {
			System.out.println(c);
		}
	}*/
	
	String s = "ciu1234";
	for(int i=0;i<s.length();i++) {
		char c = s.charAt(i);
		if(!Character.isWhitespace(c)) {
			System.out.print(c);
		}
	
	}
			
		}
	
			
	
	
	
	
	
	
}

				
				
	
	

