package edu.project.Banking_Application.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.project.Banking_Application.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	List<User> findByName(String name);
}
