package com.anucool.bankingsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.anucool.bankingsystem.dto.AccountRequest;
import com.anucool.bankingsystem.model.Account;
import com.anucool.bankingsystem.model.Transaction;
import com.anucool.bankingsystem.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
@Validated
public class AccountController {
	@Autowired
	private AccountService accountService;
	
	@GetMapping
	public List<Account>getAccounts(){
		return accountService.getAllAccounts();
	}
	@GetMapping("/{id}")
	public Account getAccount(@PathVariable Long id) {
		return accountService.getAccount(id);
	}
	@GetMapping("/owner/{owner}")
	public Account getAccount(@PathVariable String owner) {
		return accountService.getAccountByOwner(owner);
	}
	
	@PostMapping()
	public ResponseEntity<List<Account>>createAccounts(@Valid @RequestBody List<AccountRequest> accountRequests) {
		List<Account> createdAccounts = accountService.createAccounts(accountRequests);
		return new ResponseEntity<>(createdAccounts, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}/deposit")
	public Account deposit(@PathVariable Long id, @RequestParam double amount){
	    return accountService.deposit(id, amount);
	}
	
	@PutMapping("/{id}/withdraw")
	public Account withdraw(@PathVariable Long id, @RequestParam double amount) {
		return accountService.withdraw(id, amount);
		
	}
	@PutMapping("/{fromId}/{toId}/transfer")
	public Account transfer(@PathVariable Long fromId, @PathVariable Long toId, @RequestParam double amount) {
		return accountService.transfer(fromId,toId, amount);
		
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		 accountService.deleteAccount(id);
	}
	
	@GetMapping("/{id}/statement")
	public ResponseEntity<List<Transaction>> getStatement(@PathVariable Long id) {
	    List<Transaction> statement = accountService.getAccountStatement(id);
	    return ResponseEntity.ok(statement);
	}


}
