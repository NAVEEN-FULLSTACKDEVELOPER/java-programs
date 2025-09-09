package day_1;
import java.util.Scanner;
import java.util.Arrays;

public class arr1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int num[]=new int[5];
		
		for(int i=0;i<=num.length-1;i++) {
			System.out.println("Enter the values to the Array");
			num[i]=sc.nextInt();
		}
		
		System.out.println("---------------");
		
		for(int i=0;i<num.length;i++) {
			System.out.println(num[i]);}
	}

}
