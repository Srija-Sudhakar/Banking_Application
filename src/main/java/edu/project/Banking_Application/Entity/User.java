package edu.project.Banking_Application.Entity;

import java.util.Set;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class User {

	@Id	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long uid;
	
	@NotBlank (message = "Name should not be blank")
	@Size(min = 5, max = 20, message = "Name should be atleast 5 charcters")
	private String name;
	
	@Email(message = "Enter a valid email ID")
	private String email;
	
	@Size(min = 8, message = "Minimum characters should be 8")
	private String password;
	
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
	private Set<Loan> loans;
	
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "user" )
	private Set<Account> accounts;
	
	public void addLoan(Loan l) {
		loans.add(l);
		l.setUser(this);
	}
	
	public void removeLoan(Loan l) {
		loans.remove(l);
		l.setUser(null);
	}
	
	public void addAccount(Account account) {
		accounts.add(account);
		account.setUser(this);
	}
	
	public void removeAccount(Account account) {
		accounts.remove(account);
		account.setUser(null);
	}
	
}
