package com.client;
import java.util.Scanner;

import com.customException.CustomerException2;
import com.customerUtil.CustomerUtil2;



public class Client {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		CustomerUtil2 cu=new CustomerUtil2();
		
		int choice=0;
		
		do {
			
			try {
				System.out.println("Enter the choice");
				System.out.println("1. SignUp");
				System.out.println("2. SignIn");
				System.out.println("3. Delete");
				System.out.println("4. ChangePassword");
				System.out.println("5. Display All");
//				System.out.println("6. sort by Name");
//				System.out.println("7. sort by Date");
				choice=sc.nextInt();
				
				
				switch(choice) {
				case 1:cu.SignUp();
					break;
				case 2:cu.SignIn();
					break;
				case 3:cu.DeleteAccount();
					break;
				case 4:cu.changePass();
					break;
				case 5:cu.Display();
					break;
				case 0:
					break;
				}
				
				
				
				
				
				
			}catch(CustomerException2 e) {
				System.out.println(e.getMessage());
			}
			
			
			
		}while(choice!=0);
		
		
		
	}
}
