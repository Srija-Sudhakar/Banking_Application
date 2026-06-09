package edu.project.Banking_Application.Service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import edu.project.Banking_Application.Entity.Account;
import edu.project.Banking_Application.Entity.Transaction;
import edu.project.Banking_Application.Exception.NotFoudException;
import edu.project.Banking_Application.Repository.AccountRepository;
import edu.project.Banking_Application.Repository.TransactionRepository;
import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class TransactionService {

	private TransactionRepository tranrepo;
	private AccountRepository accrepo;
	
	public Transaction addTransaction(long userId,long accountId,Transaction transaction) {
		Account a= accrepo.findByIdAndUserUid(accountId, userId).orElseThrow(()-> new NotFoudException("Account", "accountId", accountId));
		a.addTransaction(transaction);
//		transaction.setDate(LocalDateTime.now()); //to save the data with date and time as of now
		return tranrepo.save(transaction);
	}
	
	public List<Transaction>getAllTransactionByUserId(long userId,int pageNo,int pagesize){
		Pageable page =PageRequest.of(pageNo, pagesize);
		return tranrepo.getAllTransactionByUserId(userId, page);
	}
	
	 public List<Transaction> getAllTransactionByuserAndAmount(long userId,double st,double end){
		 return tranrepo.getAllTransactionbyUserAndAmount(userId, st, end);
	 }
	 
	 public List<Transaction> getAllTransactionByuserAndDate(long userId,LocalDateTime st,LocalDateTime end){
		 return tranrepo.getAllTransactionbyUserAndDate(userId, st, end);
	 }

}
