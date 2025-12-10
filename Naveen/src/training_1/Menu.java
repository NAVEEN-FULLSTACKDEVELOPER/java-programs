package training_1;
import java.util.Scanner;

public class Menu {

	public static void main(String[] args){	
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcom To Musk Resturant");
		System.out.println("Enter your choice");
		System.out.println("1. Veg");
		System.out.println("2. Non-veg");                        
		int num1=sc.nextInt();                              
		                       
		int total;    
	    
	switch(num1){  
    case 1:{ 
    	System.out.println("In veg we have these items");
    	System.out.println();
    	System.out.println("1. Curd rice");
    	System.out.println("2. Lemon rice");
    	System.out.println("3. Veg fride rice");  
    	System.out.println("4. Mushroom rice");
    	System.out.println("5. Sambar rice");
    	System.out.println("Enter your choice");
    	int num=sc.nextInt(); 
    	
    	switch(num) {
    	
    	case 1:{
    		 short s1=80;
    		 short s2=10;
    		 int res=s1+s2;
    		System.out.println("Curd rice price is"+" "+s1);
    		System.out.println("Pickel price is"+" "+s2);
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		switch(str1) {      
    		case "yes":{
    			System.out.println("Enter your Name");  
        		String str2=sc.nextLine();
        		
        		System.out.println("Enter your Address");   
        		String str3=sc.nextLine();    
        		
                 System.out.println("Your Bill amount is"+ " " + res);      
        		
        		System.out.println("You can pay");   

        		int bill=sc.nextInt(); 
        		
        		if(res==bill) {
            		System.out.println("Your ordered is placed.Thank you for ordering sir.");
        		}else {
        			System.out.println("The amount you have entered is wrong");
        		}
            		
            		

        		

    		}
    		break;
    		
    		case "no":{
    			System.out.println("Thankyou");
    		}
    		break;
    		
    		default:{
    			                        
    		}     
    		

    		}
    		
    	        	
    	}
    	break; 
    	case 2:{
    		short s1=100;
    		short s2=10;
    		 short s3=50;
    		int res=s1+s2;
    		System.out.println("Lemon rice price is"+" "+s1);
    		System.out.println("Pickel price is"+" "+s2);
    		System.out.println("Egg fry price is"+" "+s3);
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		switch(str1) {      
    		case "yes":{
    			System.out.println("Enter your Name");  
        		String str2=sc.nextLine();
        		
        		System.out.println("Enter your Address");   
        		String str3=sc.nextLine();    
        		
                 System.out.println("Your Bill amount is"+ " " + res);      
        		
        		System.out.println("You can pay");   

        		int bill=sc.nextInt(); 
        		
        		if(res==bill) {
            		System.out.println("Your ordered is placed.Thank you for ordering sir.");
        		}else {
        			System.out.println("The amount you have entered is wrong");
        		}
            		
            		

        		

    		}
    		break;
    		
    		case "no":{
    			System.out.println("Thankyou");
    		}
    		break;
    		
    		default:{
    			                        
    		}     
    		

    		}
    	        	
    	}
    	break; 
    	
    	case 3:{
    		short s1=150;
    		short s2=10;
    		int res=s1+s2;
    		System.out.println("Veg fried rice price is"+" "+s1);
    		System.out.println("Sause price is"+" "+s2);
    		
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		switch(str1) {      
    		case "yes":{
    			System.out.println("Enter your Name");  
        		String str2=sc.nextLine();
        		
        		System.out.println("Enter your Address");   
        		String str3=sc.nextLine();    
        		
                 System.out.println("Your Bill amount is"+ " " + res);      
        		
        		System.out.println("You can pay");   

        		int bill=sc.nextInt(); 
        		
        		if(res==bill) {
            		System.out.println("Your ordered is placed.Thank you for ordering sir.");
        		}else {
        			System.out.println("The amount you have entered is wrong");
        		}
            		
            		

        		

    		}
    		break;
    		
    		case "no":{
    			System.out.println("Thankyou");
    		}
    		break;
    		
    		default:{
    			                        
    		}     
    		

    		}
    		
    	        	
    	}
    	break;    
    	
    	case 4:{
    		short s1=160;   
    		short s2=10;
    		int res=s1+s2;
    		System.out.println("Mushroom rice price is"+" "+s1);
    		System.out.println("Sause price is"+" "+s2);
    		
    		System.out.println("");
    		System.out.println("Sure you want to place the order (yes/no)");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		switch(str1) {      
    		case "yes":{
    			System.out.println("Enter your Name");  
        		String str2=sc.nextLine();
        		
        		System.out.println("Enter your Address");   
        		String str3=sc.nextLine();    
        		
                 System.out.println("Your Bill amount is"+ " " + res);      
        		
        		System.out.println("You can pay");   

        		int bill=sc.nextInt(); 
        		
        		if(res==bill) {
            		System.out.println("Your ordered is placed.Thank you for ordering sir.");
        		}else {
        			System.out.println("The amount you have entered is wrong");
        		}
            		
            		

        		

    		}
    		break;
    		
    		case "no":{
    			System.out.println("Thankyou");
    		}
    		break;
    		
    		default:{
    			                        
    		}     
    		

    		}
    	    }
    	break;    
    		
    	case 5:{
    		short s1=100;
    		short s2=20;
    		 int res=s1+s2;
    		System.out.println("Sambar rice price is"+" "+s1);
    		System.out.println("Water bottle price is"+" "+s2);
    		
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		
    		String str1=sc.nextLine();
    		switch(str1) {      
    		case "yes":{
    			System.out.println("Enter your Name");  
        		String str2=sc.nextLine();
        		
        		System.out.println("Enter your Address");   
        		String str3=sc.nextLine();    
        		
                 System.out.println("Your Bill amount is"+ " " + res);      
        		
        		System.out.println("You can pay");   

        		int bill=sc.nextInt(); 
        		
        		if(res==bill) {
            		System.out.println("Your ordered is placed.Thank you for ordering sir.");
        		}else {
        			System.out.println("The amount you have entered is wrong");
        		}
            		
            		

        		

    		}
    		break;
    		
    		case "no":{
    			System.out.println("Thankyou");
    		}
    		break;
    		
    		default:{
    			                        
    		}     
    		
    		
    		 }
    	break; 
    	
    	}
    	}
    break;
    }
    
    
    case 2:{
    	
    	System.out.println("In Non-Veg we have these items");
    	System.out.println();
    	System.out.println("1. chicken rice");
    	System.out.println("2. Chicken briyani");
    	System.out.println("3. prawn");
    	System.out.println("4. Mutton Bryani");
    	System.out.println("5. Fish Curry");
    	System.out.println("Enter your choice");
    	int num=sc.nextInt();
    	
    	
    	switch(num) {
    	   
    	case 1:{
    		short s1=120;
    		short s2=10;
    	    int res=s1+s2;
    		System.out.println("Chicken rice price is"+" "+s1);
    		System.out.println("sause price is"+" "+s2);
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		System.out.println("Enter your Name");
    		String str2=sc.nextLine( );
    		
    		System.out.println("Enter your Address");
    		String str3=sc.nextLine();
    		
            System.out.println("Your Bill amount is"+ " " + res);
    		
    		System.out.println("You can pay");
    		

    		int bill=sc.nextInt();
    		
    		if(res==bill) {
    		System.out.println("Your ordered is placed.Thank you for ordering");
    		}else {
    		System.out.println("The Entered amount is wrong.Please enter the right amount");}
    			
    		
    	}
    	break;
    	
    	case 2:{
    		short s1=320;   
    		short s2=45;
    		int res=s1+s2;
    		System.out.println("chicken briyani is"+" "+s1);      
    		System.out.println("Bread Halwa is"+" "+s2);  
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		System.out.println("Enter your Name");
    		String str2=sc.nextLine();
    		
    		System.out.println("Enter your Address");
    		String str3=sc.nextLine();
    		
            System.out.println("Your Bill amount is"+ " " + res);
    		
    		System.out.println("You can pay");

    		int bill=sc.nextInt();
    		
    		if(res==bill) {
        		System.out.println("Your ordered is placed.Thank you for ordering");
    		}else {
        		
        		System.out.println("The Entered amount is wrong.Please enter the right amount");}

    		
    	}
    	break;
    	
    	case 3:{
    		short s1=300;
    		short s2=30;
    		int res=s1+s2;
    		System.out.println("prawn price is"+" "+s1);
    		System.out.println("Water bottle is"+" "+s2);
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		System.out.println("Enter your Name");
    		String str2=sc.nextLine();
    		
    		System.out.println("Enter your Address");
    		String str3=sc.nextLine();
    		
            System.out.println("Your Bill amount is"+ " " + res);
    		
    		System.out.println("You can pay");

    		int bill=sc.nextInt();
    		
    		if(res==bill) {
        		System.out.println("Your ordered is placed.Thank you for ordering");
        		}else {
        		
        		System.out.println("The Entered amount is wrong.Please enter the right amount");}

    		
    	}
    	break;  
    	
    	case 4:{
    		short s1=420;
    		short s2=45;
    		int res=s1+s2;
    		System.out.println("Mutton Briyani is"+" "+s1);
    		System.out.println("Bread Halwa is"+" "+s2);
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		
    		System.out.println("Enter your Name");
    		String str2=sc.nextLine();
    		
    		System.out.println("Enter your Address");
    		String str3=sc.nextLine();
    		
            System.out.println("Your Bill amount is"+ " " + res);
    		
    		System.out.println("You can pay");

    		int bill=sc.nextInt();
    		
    		if(res==bill) {
        		System.out.println("Your ordered is placed.Thank you for ordering");
    		}else {	
        		System.out.println("The Entered amount is wrong.Please enter the right amount");
    		}
    		
    	}
    	break;      
    	
    	case 5:{
    		short s1=300;
    		short s2=30;
    		int res=s1+s2;
    		System.out.println("Fish curry is"+" "+s1);            
    		System.out.println("Water bottle  is"+" "+s2); 
    		System.out.println("");
    		System.out.println("Sure you want to place the order");
    		sc.nextLine();
    		String str1=sc.nextLine();
    		
    		System.out.println("Enter your Name");
    		String str2=sc.nextLine();
    		
    		System.out.println("Enter your Address");
    		String str3=sc.nextLine(); 
    		
            System.out.println("Your Bill amount is"+ " " + res);
    		
    		System.out.println("You can pay");

    		int bill=sc.nextInt();
    		
    		if(res==bill) {
        		System.out.println("Your ordered is placed.Thank you for ordering");
    		}else {
        		
        		System.out.println("The Entered amount is wrong.Please enter the right amount");
    	}

    		
    	}
    	break;         

   }
    break;
    }
    
    default:{
    	System.out.println("The entered option is not there");
    }
    
    
   
	
sc.close();
    
    
    
    }

    }
}
