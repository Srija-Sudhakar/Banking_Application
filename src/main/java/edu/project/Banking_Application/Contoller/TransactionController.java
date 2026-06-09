package edu.project.Banking_Application.Contoller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.project.Banking_Application.Entity.Transaction;
import edu.project.Banking_Application.Service.TransactionService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class TransactionController {

	@Autowired
	private TransactionService transactionserv;
	

	//http://localhost:8080/users/1/accounts/1/transactions
		@PostMapping("/users/{userId}/accounts/{accountId}/transactions")
		public Transaction addTransaction(@PathVariable long userId,@PathVariable long accountId,@RequestBody Transaction transaction) {
			return transactionserv.addTransaction( userId, accountId, transaction);
		}
		
		
		//http://localhost:8080/users/1/transactions?pageNo=1&pagesize=5
		@GetMapping("/users/{userId}/transactions")
		public List<Transaction> getAllTransactionByUserId(@PathVariable long userId,@RequestParam(required =false,defaultValue = "0") int pageNo,
				@RequestParam(defaultValue = "5",required = false)int pagesize ){
			return transactionserv.getAllTransactionByUserId(userId, pageNo, pagesize);
		}
		
		
		//http://localhost:8080/users/1/transactions/amounts?st=1000&end=5000
		@GetMapping("/users/{userId}/transactions/amounts")
		public List<Transaction>getAllTransactionByuserAndAmount(@PathVariable long userId,@RequestParam double st, @RequestParam double end){
			 return transactionserv.getAllTransactionByuserAndAmount(userId, st, end);
		}
		
		
		//http://localhost:8080/users/1/transactions/date?st=2026-06-03T20:02:26.06&end=2026-06-03T20:10:24.28
		@GetMapping("/users/{userId}/transactions/date")
		public List<Transaction>getAllTransactionByuserAndDate(@PathVariable long userId,@RequestParam @DateTimeFormat(iso=ISO.DATE_TIME) LocalDateTime st,
				@DateTimeFormat(iso = ISO.DATE_TIME) @RequestParam LocalDateTime end){
			 return transactionserv.getAllTransactionByuserAndDate(userId, st, end);
		}
		
}
