package demo.util;

/*
 * Write a program to print prime numbers between 1 to 100. 

   output: 1 2 3 5 7 11 13 17 19 23 29 ... 
 */
public class Problem2 {
	
	boolean isPrime(int n) {
		boolean flag=true;
		
		for(int i=2;i<n/2;i++) {
			if(n%i==0) {
				flag=false;
				break;
			}
		}
		
		return flag;
	}
	public static void main(String[] args) {
		Problem2 obj =new Problem2();
		for(int i=1;i<=100;i++) {
			if(obj.isPrime(i)) {
				System.out.print(i+" ");
			}
		}

	}

}
