package edu.project.Banking_Application.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import edu.project.Banking_Application.Entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{
	
	
	@Query(value="select t from Transaction t where t.account.user.uid=?1 order by date")
	List<Transaction>getAllTransactionByUserId(long userId,Pageable pageable);
	
	
	@Query(value="select t from Transaction t where t.account.user.uid = ?1 and t.date between ?2 and ?3")
	List<Transaction> getAllTransactionbyUserAndDate(long userId,LocalDateTime st,LocalDateTime end);
	
	
	@Query(value="select t from Transaction t where t.account.user.uid = ?1 and t.amount between ?2 and ?3")
	List<Transaction> getAllTransactionbyUserAndAmount(long userId,double st,double end);
}
