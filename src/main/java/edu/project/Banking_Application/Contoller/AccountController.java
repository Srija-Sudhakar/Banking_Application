package edu.project.Banking_Application.Contoller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.project.Banking_Application.Entity.Account;
import edu.project.Banking_Application.Service.AccountService;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/users/{userId}/accounts")
public class AccountController {
	
	
	@Autowired
    private AccountService accountserv;

    @GetMapping("/{accountId}")
    public Account getAccountById(@PathVariable long userId,@PathVariable long accountId) {
        return accountserv.getAccountById(userId, accountId);
    }

    @PostMapping
    public Account createAccount(@PathVariable long userId,@RequestBody Account account) {
        return accountserv.createAccount(userId, account);
    }

    @DeleteMapping("/{accountId}")
    public String deleteAccount(@PathVariable long userId, @PathVariable long accountId) {
        return accountserv.deleteAccount(userId, accountId);
    }

    @GetMapping
    public List<Account> getAllAccountByUserId(@PathVariable long userId) {
        return accountserv.getAllAccountByUserId(userId);
    }
}
