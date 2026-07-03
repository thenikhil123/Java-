//package com.validation;
//
//
//
//import java.util.List;
//
//import com.customException.CustomerException2;
//import com.customer.Customer2;
//
//public class Validation {
//	
//	public static void Validate(String email) throws CustomerException2 {
//		if(!email.contains("@gmail.com")) {
//			throw new CustomerException2(" Invalid Email");
//		}
//	}
//	
//	
//	
//	public static void duplicateEmail(String email, List<Customer2> list) throws CustomerException2 {
//		Customer2 c=new Customer2(email);
//		if(list.contains(c)) {
//			throw new CustomerException2(" Already exist");
//		}
//	}
//}
