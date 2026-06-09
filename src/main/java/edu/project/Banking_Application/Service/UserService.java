package edu.project.Banking_Application.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.project.Banking_Application.Entity.User;
import edu.project.Banking_Application.Exception.NotFoudException;
import edu.project.Banking_Application.Repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {

	@Autowired
	private UserRepository userrepo;
	
	public User createUser(User user) {
		return userrepo.save(user);
	}
	
	public User fetchUserById(Long id) {
		return userrepo.findById(id). orElseThrow(()-> new NotFoudException("User","Id",id));
	}
	
	public String deleteUserById(Long id) {
		User u= userrepo.findById(id).orElseThrow(()-> new NotFoudException("User","Id",id));
		userrepo.delete(u);
		return "Data Deleted";
	}
	
	public List<User> searchByUserName (String name){
		return userrepo.findByName(name);
	}
}
