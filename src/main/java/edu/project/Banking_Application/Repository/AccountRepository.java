package edu.project.Banking_Application.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.project.Banking_Application.Entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
	
	Optional<Account> findByIdAndUserUid(long accountId, long userId);
	
	List<Account> findByUserUid(long userId);
}
