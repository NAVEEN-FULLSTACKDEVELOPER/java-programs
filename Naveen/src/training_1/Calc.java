package training_1;

import java.util.Scanner;

public class Calc {  

	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);    
		
		System.out.println("Enter the Calculation you want to do : +");
		System.out.println("Enter the Calculation you want to do : -");
		System.out.println("Enter the Calculation you want to do : *");
		System.out.println("Enter the Calculation you want to do : /");
		
		char ch=sc.next().charAt(0);      
		
		switch(ch) {    
		case '+':{  
			System.out.println("Enter the numbers");
			int num1=sc.nextInt();
			int num2=sc.nextInt();
			System.out.println(num1+num2);
			}
		break;
		
		case '-':{
			System.out.println("Enter the numbers");
			int num1=sc.nextInt();
			int num2=sc.nextInt();
			System.out.println(num1-num2);
			}
		break;
		
		case '*':{
			System.out.println("Enter the numbers");
			int num1=sc.nextInt();
			int num2=sc.nextInt();
			System.out.println(num1*num2);
			}
		break;
		
		case '/':{
			System.out.println("Enter the numbers");
			double num1=sc.nextDouble();
			double num2=sc.nextDouble();
			System.out.println(num1/num2);
			}
		break;
		default :{
			System.out.println("The number you have entered is Wrong");
		}
		}  
		
		sc.close();  
		
		
		

	}

}
