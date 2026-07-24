package com.anucool.bankingsystem.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class AccountRequest {

	
		@NotBlank(message = "Owner name cannot be empty")
	    private String owner;

	    @PositiveOrZero(message = "Balance cannot be negative")
	    private double balance;
		
		
		// Auto-generated constructor stub
	    public AccountRequest() {}
	    public String getOwner() { return owner; }
	    public void setOwner(String owner) { this.owner = owner; }
	    public double getBalance() { return balance; }
	    public void setBalance(double balance) { this.balance = balance; }
	    
	

}
