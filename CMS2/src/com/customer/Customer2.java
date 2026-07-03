package com.customer;

import java.time.LocalDate;
import java.util.Objects;



public class Customer2 {

	private int ID;
	private  String FirstName;
	private  String LastName;
	private  String Email;
	private String Password;
	private ServicePlan Plan;
	private LocalDate dob;
	private static int  counter; 
	
	static {
		counter=100;
	}

	public Customer2(String firstName, String lastName, String email, String password, String dob, String plan) {
		super();
		ID = counter;
		counter++;
		FirstName = firstName;
		LastName = lastName;
		Email = email;
		Password = password;
		Plan = ServicePlan.valueOf(plan.toUpperCase());
		this.dob =LocalDate.parse(dob);
	}

	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public String getFirstName() {
		return FirstName;
	}

	public void setFirstName(String firstName) {
		FirstName = firstName;
	}

	public String getLastName() {
		return LastName;
	}

	public void setLastName(String lastName) {
		LastName = lastName;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public ServicePlan getPlan() {
		return Plan;
	}

	public void setPlan(ServicePlan plan) {
		Plan = plan;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public static int getCounter() {
		return counter;
	}

	public static void setCounter(int counter) {
		Customer2.counter = counter;
	}

	@Override
	public String toString() {
		return "Customer2 [ID=" + ID + ", FirstName=" + FirstName + ", LastName=" + LastName + ", Email=" + Email
				+ ", Password=" + Password + ", Plan=" + Plan +",Cost= "+ Plan.getCost() +", dob=" + dob + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(Email, FirstName, ID, LastName, Password, Plan, dob);
	}

	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Customer2) {
			Customer2 c=(Customer2)obj;
			return this.Email.equals(c.Email);
		}
		return false;
	}
	
	
}
