package java_program;

import java.util.Scanner;

public class primeNumber {

	public static void main(String[] args) {
		int n , count = 0;
		System.out.println("Enter any Number");
		Scanner r = new Scanner(System.in);
		n=r.nextInt();
		for(int i =1; i<=n ; i ++) {
			if(n%i==0) {
				count ++;
			}
		}
		if(count==2) {
			System.out.println("Number is prime");
		}else {
			System.out.println("Number is not prime");
		}
		
		
	
	}

}
