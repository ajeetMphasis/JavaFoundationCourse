package demo.util;

import java.util.Scanner;

/*
 * Write a program to count the number of vowels and consonants in a given string. 
 */
public class Problem6 {

	public static void main(String[] args) {
		int vowels=0,consonants=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string: ");
		String s=sc.nextLine();
		
		char[] arr= s.toCharArray();
		
		int n=arr.length-1;
		
		for(int i=0;i<=n;i++) {
			char ch=arr[i];
			if(ch=='a'|| ch=='e'|| ch=='i' || ch=='o' || ch=='u') {
				vowels++;
			}
			else {
				consonants++;
			}
		}
		
		System.out.println("Vowels count "+vowels+" Consonant count "+consonants);
		
		sc.close();
	}

}
