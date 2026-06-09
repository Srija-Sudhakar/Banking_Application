package edu.project.Banking_Application.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import edu.project.Banking_Application.Entity.Loan;
import edu.project.Banking_Application.Entity.User;
import edu.project.Banking_Application.Exception.NotFoudException;
import edu.project.Banking_Application.Repository.LoanRepository;
import edu.project.Banking_Application.Repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Service
@AllArgsConstructor

public class LoanService {
	
	@Autowired
	private LoanRepository loanrepo;
	@Autowired
	private UserRepository userrepo;
	
	@Transactional
	public Loan applyLoan (Long userId, Loan loan) {
		
		User u = userrepo.findById(userId).orElseThrow(()-> new NotFoudException("User", "Id", userId));
		u.addLoan(loan);
		return loanrepo.save(loan);
	}
	
	public Loan getLoanByIDLoan(long userId,long loanId) {
		return loanrepo.findByUserUidAndId(userId, loanId).orElseThrow(()-> new NotFoudException("Loan", "Id", loanId));
	}
	
	@Transactional
	public String deleteLoan(Long userId, Long loanId) {
		
		Loan l = loanrepo.findByUserUidAndId(userId, loanId).orElseThrow(()-> new NotFoudException("Loan", "Id", loanId));
		
		loanrepo.delete(l);
		return "Data deleted";
	}
	
	
	public List<Loan> getLoanByUserId(long userId){
		return loanrepo.getLoanByUserId(userId);
	}
	
	
	public String repayLoan(long userId, long loanId, double amount) {
		
		Loan l = loanrepo.findByUserUidAndId(userId,loanId).orElseThrow(()-> new NotFoudException("Loan", "Id", loanId));
		l.setBalance(l.getBalance() - amount);
		
		if(l.getBalance() <= 0) {
			l.setStatus("repaid");
		}
		loanrepo.save(l);
		return "Loan amount paid";
	}
	
	
	
	public String getLoanStatus(long userId,long loanId) {
		Loan l = loanrepo.findByUserUidAndId(userId,loanId).orElseThrow(()-> new NotFoudException("Loan", "Id", loanId));
		
		return l.getStatus();
	}
}
