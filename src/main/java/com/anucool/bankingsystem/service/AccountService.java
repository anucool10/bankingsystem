package com.anucool.bankingsystem.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anucool.bankingsystem.dto.AccountRequest;
import com.anucool.bankingsystem.exception.ResourceNotFoundException;
import com.anucool.bankingsystem.model.Account;
import com.anucool.bankingsystem.model.Transaction;
import com.anucool.bankingsystem.repository.AccountRepository;
import com.anucool.bankingsystem.repository.TransactionRepository;


@Service
public class AccountService {
	
@Autowired
private final AccountRepository accountRepository;
private final TransactionRepository transactionRepository;

public AccountService(AccountRepository accountRepository,TransactionRepository transactionRepository ) {
	this.transactionRepository = transactionRepository;
	this.accountRepository = accountRepository;
	
}

	public List<Account> createAccounts(List<AccountRequest> requests ) {
		List<Account>accountsToSave = requests.stream()
			.map(this::convertToEntity)
			.toList();
		return accountRepository.saveAll(accountsToSave);
		
	}
	
	public Account getAccount(Long id){
		return accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Account not found with id: "+id));	
	}
	public List<Account>getAllAccounts(){
		return accountRepository.findAll();
	}
	public Account deposit(Long id, double amount) {
		Account account = accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Account not found with id: "+id));	
		account.setBalance(account.getBalance()+amount);
		accountRepository.save(account);
		Transaction tx = new Transaction();
		tx.setType("Deposit");
		tx.setAmount(amount);
		tx.setTimestamp(LocalDateTime.now());
		tx.setAccount(account);
		transactionRepository.save(tx);
		return account;
		
		
		
			
				
	}
	public Account withdraw(Long id, double amount) {
		Account account = accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Account not found with id: "+id));	
	
		if(account.getBalance()>=amount) {
			account.setBalance(account.getBalance()-amount);
			Account savedAccount = accountRepository.save(account);		
			Transaction tx = new Transaction();
			tx.setType("Withdraw");
			tx.setAmount(amount);
			tx.setTimestamp(LocalDateTime.now());
			tx.setAccount(account);
			transactionRepository.save(tx);
			
			return savedAccount;
		}else {
			throw new RuntimeException("Insufficient funds");
			
		}
			
			
		
		
		
		
	}
	
	public Account transfer(Long fromId,Long toId, double amount) {
		Account fromAccount = accountRepository.findById(fromId).orElseThrow(()->new ResourceNotFoundException("Account not found with id: "+fromId));
		Account toAccount = accountRepository.findById(toId).orElseThrow(()->new ResourceNotFoundException("Account not found with id: "+toId));
		
		if(fromAccount.getBalance()>=amount) {
			fromAccount.setBalance(fromAccount.getBalance()-amount);
			toAccount.setBalance(toAccount.getBalance()+amount);
			 accountRepository.save(toAccount);
			 Account savedTransfer = accountRepository.save(fromAccount);
			 Transaction tx = new Transaction();
			 tx.setType("Transfer");
			 tx.setAmount(amount);
			 tx.setTimestamp(LocalDateTime.now());
			 tx.setAccount(fromAccount);
			 tx.setDescription("Transferred from "+ fromAccount.getOwner());
			 transactionRepository.save(tx);
			 
			 return savedTransfer;
			
		}else {
			throw new RuntimeException("Insufficient funds");	
			
		}
		
		
	}
	
	public void  deleteAccount(Long id) {
		Account account = accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Account not found: "+id));
		accountRepository.deleteById(id);
	}
	public Account getAccountByOwner(String owner) {
		return accountRepository.findByOwner(owner).orElseThrow(()->new ResourceNotFoundException("Owner not found: "+owner));
	}
	public Account convertToEntity(AccountRequest request) {
		Account account = new Account();
		account.setOwner(request.getOwner());
		account.setBalance(request.getBalance());
		return account;	
		
	}
	public List<Transaction> getAccountStatement(Long accountId) {
	    // Optional: verify the account exists first
	    if (!accountRepository.existsById(accountId)) {
	        throw new ResourceNotFoundException("Account not found with id: " + accountId);
	    }
	    
	    return transactionRepository.findByAccountId(accountId);
	}

}
