package edu.project.Banking_Application.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.project.Banking_Application.Entity.Account;
import edu.project.Banking_Application.Entity.User;
import edu.project.Banking_Application.Exception.NotFoudException;
import edu.project.Banking_Application.Repository.AccountRepository;
import edu.project.Banking_Application.Repository.UserRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AccountService {

	@Autowired
	private AccountRepository accountrepo;
	@Autowired
	private UserRepository userrepo;
	
	public Account getAccountById(long userId, long accountId) {
		return accountrepo.findByIdAndUserUid(accountId, userId).orElseThrow(()-> new NotFoudException("Account","AccountId",accountId));
	}
	
	public Account createAccount(long userId, Account account) {
		User u = userrepo.findById(userId).orElseThrow(()-> new NotFoudException("User", "userId", userId));
		u.addAccount(account);
		return accountrepo.save(account);
	}
	
	public String deleteAccount(long userId, long accountId) {
		User u = userrepo.findById(userId).orElseThrow(() -> new NotFoudException("User", "userId", userId));
        Account a = accountrepo.findById(accountId).orElseThrow(() ->new NotFoudException("Account", "AccountId", accountId));
        u.removeAccount(a);
        accountrepo.delete(a);
        return "Data deleted";
    }

    public List<Account> getAllAccountByUserId(long userId) {
        return accountrepo.findByUserUid(userId);
    }
}
