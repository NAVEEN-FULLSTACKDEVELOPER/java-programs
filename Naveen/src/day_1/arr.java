package day_1;

public class arr {  
	
	public static int add(int n1,int n2) {
		
		System.out.println("This method will print Additon of two numbwers");
		return n1+n2;
	} 
	
public static int sub(int n3,int n4) {  
		
		System.out.println("This method will print Subtraction of two numbwers");
		return n3-n4;
	}

public static int multi(int n1,int n2) {
	
	System.out.println("This method will print Multiplication of two numbwers");
	return n1*n2;
}

public static double div(double n1,double n2) {
	if(n2==0) {
		System.out.println("Cannot divide by zer0");
	     return 0;
	}
	
		else {
			System.out.println("this method will provide the Division of two numbers");
			return n1/n2;
		}  
	
	
	
}           



	public static void main(String[] args) {
		
       int result=add(2,3);
       System.out.println(result);
       
       int result1=sub(2,3);
       System.out.println(result1);
       
       int result2=multi(4,5);
       System.out.println(result2);
       
       double result3=div(376,5);
       System.out.println(result3);              
}
}
