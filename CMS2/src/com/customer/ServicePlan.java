package com.customer;

public enum ServicePlan {
	GOLD(2000),SILVER(3000),DIAMOND(4000);
	                          
	
	private int cost;
	ServicePlan(int cost) {
		this.cost=cost;
	}
	
	
	public int getCost() {
		return cost;
	}
	

}
