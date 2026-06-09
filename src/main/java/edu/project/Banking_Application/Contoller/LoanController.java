package edu.project.Banking_Application.Contoller;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import edu.project.Banking_Application.Entity.Loan;
import edu.project.Banking_Application.Service.LoanService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class LoanController {

	private LoanService loanserv;
	
	@PostMapping("/users/{userId}/loans")
	public Loan applyLoan(@PathVariable Long userId ,@RequestBody Loan loan) {
		return loanserv.applyLoan(userId, loan);
	}
	
	@GetMapping("users/{userId}/loans/{loanId}")
	public Loan getLoanById(@PathVariable long userId,@PathVariable long loanId) {
		return loanserv.getLoanByIDLoan(userId, loanId);
	}
	
	@DeleteMapping("/users/{userId}/loans/{loanId}")
	public String deleteLoan(@PathVariable long userId,@PathVariable long loanId) {
		return loanserv.deleteLoan(userId, loanId);
	}
	
	@GetMapping("/users/{userId}/loans")
	public List<Loan> getLoanByUserId(@PathVariable long userId){
		return loanserv.getLoanByUserId(userId);
	}
	
	
	@PutMapping("/users/{userId}/loans/{loanId}/repay/{amount}")
	public String repayLoan(@PathVariable long userId,@PathVariable long loanId,@PathVariable double amount) {
		return loanserv.repayLoan(userId, loanId, amount);
	}
	
	@GetMapping("/users/{userId}/loans/{loanId}/status")
	public String getLoanStatus(@PathVariable long userId,@PathVariable long loanId) {
		return loanserv.getLoanStatus(userId, loanId);
	}
}
