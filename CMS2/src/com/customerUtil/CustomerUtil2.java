package com.customerUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.customer.Customer2;

public class CustomerUtil2 {
//	String firstName, String lastName, String email, String password, ServicePlan plan,
//	String dob
	  Scanner sc=new Scanner(System.in);
	  
	 List<Customer2> list=new ArrayList<>();
	  
	  
	  public void SignUp() {
		
			System.out.println("Enter the First Name");
			String Fname=sc.next();
			
			System.out.println("Enter the Last Name");
			String Lname=sc.next();
			
			System.out.println("Enter the Email Id");
			String email=sc.next();
		
			
			System.out.println("Enter the Password");
			String pass=sc.next();
			
			System.out.println("Enter the Dob YYYY-MM-DD");
			String  dob=sc.next();
			
			System.out.println("Enter the Service Plan");
			String  Plan=sc.next();

			
			Customer2 c=new Customer2( Fname,Lname,email,pass,dob,Plan);
			
			list.add(c);
			  
	  }
	  
	  public void Display() {
		  for(int i=0; i<list.size();i++) {
			  System.out.println(list.get(i));
		  }
	  }
	  
	  
	  
	  public void SignIn() {
		    System.out.println("Enter the Email Id");
			String email=sc.next();
		
			System.out.println("Enter the Password");
			String pass=sc.next();
			
			 for(int i=0; i<list.size();i++) {
				  if( list.get(i).getEmail().equals(email)) {
					  if(list.get(i).getPassword().equals(pass)) {
						  System.out.println(list.get(i));
						  return ;
					  }else {
						  System.out.println(" Wrong Password");
						  return;
					  }
				  } 
			  }
			 
			 System.out.println("Invalid Email");
	  }
	  
	  
	  
	  
	  public void changePass() {
		  
		  System.out.println("Enter the Email Id");
			String email=sc.next();
		
			System.out.println("Enter the  Current Password");
			String pass=sc.next();
			
			 for(int i=0; i<list.size();i++) {
				  if( list.get(i).getEmail().equals(email)) {
					  if(list.get(i).getPassword().equals(pass)) {
						System.out.println("Enter the  New Password");
						String pass1=sc.next();
							
						list.get(i).setPassword(pass1);
						System.out.println("Password Changed");
						  return ;
					  }else {
						  System.out.println(" Wrong Password");
						  return;
					  }
				  } 
			  }
			 
			 System.out.println("Invalid Email");
		  
	  }
	  
	  
	  public void DeleteAccount() {
		 
		  System.out.println("Enter the Email Id");
		  String email=sc.next();
		  
		  list.removeIf(Customer2-> Customer2.getEmail().equals(email) );
		  
		  
//		  for(int i=0;i<list.size();i++) {
//			  if(list.get(i).equals(email)) {
//				  list.remove(i);
//			  }
//		  }
		  
	  }
	  

}
