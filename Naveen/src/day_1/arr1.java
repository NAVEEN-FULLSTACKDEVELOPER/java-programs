package day_1;
import java.util.Scanner;
import java.util.Arrays;

public class arr1 {

	public static void main(String[] args) {
		
//	int num=7;
//	int sum=0;
//	boolean ispronic=false;
//	
//	for(int i=1;i<6;i++) {
//		sum=i*(i+1);
//		if(num==sum) {
//			ispronic=true;
//			break;
//		}
//	}
//	if(ispronic)
//		System.out.println("it is pronic");
//	else
//		System.out.println("it is not pronic");
		
		//perfect number
		
//		int num=6;
//		int sum=0;
//		
//		for(int i=1;i<6;i++) {
//			if(num%i==0) {
//				sum+=i;
//			}
//		}
//		System.out.println(num==sum?"it is a perfect number":"it is not a perfect number");
		
		//xylem or phoemmm  l
		int num=121;
		int temp=num;
		int first=0;
		int sum=0;
		int last=num%10;
		num/=10;
	       
		while(num>10) {
			int digit=num%10;
			sum+=digit;
			num/=10;
	}
	first=num;
		int extreme=first+last;
		System.out.println(sum==extreme?"it is an xylem":"it is a phoem");
	}

}
